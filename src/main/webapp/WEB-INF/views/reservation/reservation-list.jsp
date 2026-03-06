<%@ taglib prefix="c" uri="jakarta.tags.core" %>
    <jsp:include page="../common/header.jsp" />

    <div class="flex justify-between items-center mb-6">
        <h1 class="text-3xl font-bold text-gray-800">Reservations</h1>
        <a href="${pageContext.request.contextPath}/reservation?action=new"
            class="bg-blue-600 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded shadow">
            <i class="fas fa-plus mr-2"></i>New Reservation
        </a>
    </div>

    <div class="bg-white shadow-md rounded my-6 overflow-x-auto">
        <table class="min-w-full table-auto">
            <thead>
                <tr class="bg-gray-200 text-gray-600 uppercase text-sm leading-normal">
                    <th class="py-3 px-6 text-left">Res #</th>
                    <th class="py-3 px-6 text-left">Guest Name</th>
                    <th class="py-3 px-6 text-center">Room</th>
                    <th class="py-3 px-6 text-center">Check-In</th>
                    <th class="py-3 px-6 text-center">Check-Out</th>
                    <th class="py-3 px-6 text-center">Status</th>
                    <th class="py-3 px-6 text-center">Actions</th>
                </tr>
            </thead>
            <tbody class="text-gray-600 text-sm font-light">
                <c:forEach var="res" items="${reservations}">
                    <tr class="border-b border-gray-200 hover:bg-gray-100">
                        <td class="py-3 px-6 text-left whitespace-nowrap">
                            <span class="font-medium">${res.reservationNumber}</span>
                        </td>
                        <td class="py-3 px-6 text-left">
                            <div class="flex items-center">
                                <span>${res.guest.fullName}</span>
                            </div>
                        </td>
                        <td class="py-3 px-6 text-center">
                            <span
                                class="bg-purple-200 text-purple-600 py-1 px-3 rounded-full text-xs">${res.room.roomNumber}</span>
                        </td>
                        <td class="py-3 px-6 text-center">
                            ${res.checkInDate}
                        </td>
                        <td class="py-3 px-6 text-center">
                            ${res.checkOutDate}
                        </td>
                        <td class="py-3 px-6 text-center">
                            <span class="
                            ${res.status == 'CONFIRMED' ? 'bg-green-200 text-green-600' : 
                              res.status == 'PENDING' ? 'bg-yellow-200 text-yellow-600' : 
                              res.status == 'CANCELLED' ? 'bg-red-200 text-red-600' : 'bg-gray-200 text-gray-600'} 
                            py-1 px-3 rounded-full text-xs">
                                ${res.status}
                            </span>
                        </td>
                        <td class="py-3 px-6 text-center">
                            <div class="flex item-center justify-center">
                                <a href="${pageContext.request.contextPath}/reservation?action=view&id=${res.reservationNumber}"
                                    class="w-4 mr-2 transform hover:text-purple-500 hover:scale-110">
                                    <i class="fas fa-eye"></i>
                                </a>
                                <!-- 
                            <div class="w-4 mr-2 transform hover:text-blue-500 hover:scale-110 cursor-pointer">
                                <i class="fas fa-edit"></i>
                            </div>
                            <div class="w-4 mr-2 transform hover:text-red-500 hover:scale-110 cursor-pointer">
                                <i class="fas fa-trash-alt"></i>
                            </div>
                            -->
                            </div>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        <c:if test="${empty reservations}">
            <div class="p-6 text-center text-gray-500">
                No reservations found.
            </div>
        </c:if>
    </div>

    <jsp:include page="../common/footer.jsp" />
