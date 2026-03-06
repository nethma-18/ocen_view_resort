<%@ page contentType="text/html;charset=UTF-8" %>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <title>Room Availability - Ocean View Resort</title>
            <script src="https://cdn.tailwindcss.com"></script>
            <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
        </head>

        <body class="bg-gray-100 min-h-screen">

            <jsp:include page="../common/header.jsp" />

            <div class="container mx-auto px-4 py-8 max-w-6xl">
                <div class="flex items-center justify-between mb-8">
                    <h1 class="text-3xl font-bold text-gray-800">Room Availability</h1>
                    <a href="${pageContext.request.contextPath}/dashboard" class="text-blue-600 hover:text-blue-800">
                        <i class="fas fa-arrow-left mr-2"></i> Back to Dashboard
                    </a>
                </div>

                <div class="bg-white rounded-lg shadow-md overflow-hidden">
                    <div class="p-6 border-b border-gray-200">
                        <form action="${pageContext.request.contextPath}/room" method="GET" class="w-full">
                            <input type="hidden" name="action" value="availability">
                            <div class="flex flex-col md:flex-row gap-4 items-end">
                                <div class="flex-1">
                                    <label class="block text-sm font-medium text-gray-700 mb-1">Check-in Date</label>
                                    <input type="date" name="checkIn" value="${checkIn}" required
                                        class="w-full border-gray-300 rounded-md shadow-sm focus:ring-blue-500 focus:border-blue-500 p-2 border">
                                </div>
                                <div class="flex-1">
                                    <label class="block text-sm font-medium text-gray-700 mb-1">Check-out Date</label>
                                    <input type="date" name="checkOut" value="${checkOut}" required
                                        class="w-full border-gray-300 rounded-md shadow-sm focus:ring-blue-500 focus:border-blue-500 p-2 border">
                                </div>
                                <div>
                                    <button type="submit"
                                        class="bg-blue-600 hover:bg-blue-700 text-white font-bold py-2 px-6 rounded transition">
                                        <i class="fas fa-search mr-2"></i> Check Availability
                                    </button>
                                </div>
                            </div>
                        </form>
                    </div>

                    <!-- Dynamic content based on search results -->
                    <c:choose>
                        <c:when test="${not empty availableRooms}">
                            <div class="p-6 bg-gray-50 border-b border-gray-100">
                                <p class="text-gray-600"><span class="font-bold">${availableRooms.size()}</span> rooms
                                    available for your selected dates.</p>
                            </div>
                            <div class="p-6 grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
                                <c:forEach var="room" items="${availableRooms}">
                                    <div
                                        class="bg-white border text-left rounded-lg p-5 shadow-sm hover:shadow-md transition flex flex-col justify-between">
                                        <div>
                                            <div class="flex justify-between items-center mb-3">
                                                <h3 class="text-xl font-bold text-gray-800">Room ${room.roomNumber}</h3>
                                                <span
                                                    class="bg-green-100 text-green-800 text-xs font-bold px-2.5 py-1 rounded">Available</span>
                                            </div>
                                            <p class="text-gray-600 text-sm mb-2"><i class="fas fa-bed mr-1"></i>
                                                ${room.roomType.typeName}</p>
                                            <p class="text-gray-500 text-xs mb-4">${room.roomType.description}</p>
                                            <p class="text-gray-600 text-sm mb-4"><i
                                                    class="fas fa-user-friends mr-1"></i> Capacity:
                                                ${room.roomType.capacity} Guests</p>
                                        </div>
                                        <div
                                            class="flex justify-between items-center mt-auto pt-4 border-t border-gray-100">
                                            <div class="text-xl font-bold text-blue-600">
                                                $${room.roomType.basePrice}<span
                                                    class="text-xs font-normal text-gray-500 block">/night</span></div>
                                            <a href="${pageContext.request.contextPath}/reservation?action=new&roomId=${room.roomId}&checkIn=${checkIn}&checkOut=${checkOut}"
                                                class="bg-blue-50 text-blue-700 hover:bg-blue-100 font-semibold py-2 px-4 rounded transition">
                                                Book Now
                                            </a>
                                        </div>
                                    </div>
                                </c:forEach>
                            </div>
                        </c:when>
                        <c:when test="${not empty checkIn and empty availableRooms}">
                            <div class="p-6 text-center text-gray-600 py-16">
                                <i class="fas fa-frown fa-4x mb-4 text-gray-300"></i>
                                <h3 class="text-xl font-medium text-gray-800 mb-2">No rooms available</h3>
                                <p>We're sorry, there are no rooms available for the selected dates. Try adjusting your
                                    dates.</p>
                            </div>
                        </c:when>
                        <c:otherwise>
                            <div class="p-6 text-center text-gray-600 py-16">
                                <i class="fas fa-bed fa-4x mb-4 text-gray-300"></i>
                                <h3 class="text-xl font-medium text-gray-800 mb-2">Select dates to view available rooms
                                </h3>
                                <p>Use the calendar controls above to find open rooms for your guests.</p>
                            </div>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>

        </body>

        </html>