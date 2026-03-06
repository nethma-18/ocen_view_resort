<%@ taglib prefix="c" uri="jakarta.tags.core" %>
    <jsp:include page="../common/header.jsp" />

    <div class="container mx-auto p-6">
        <div class="flex justify-between items-center mb-6">
            <h1 class="text-3xl font-bold text-gray-800">Reservation Details</h1>
            <a href="${pageContext.request.contextPath}/reservation?action=list"
                class="text-blue-500 hover:text-blue-700">
                <i class="fas fa-arrow-left mr-1"></i> Back to List
            </a>
        </div>

        <div class="bg-white shadow-md rounded-lg p-6">
            <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
                <div>
                    <label class="block text-sm font-bold text-gray-500 uppercase">Reservation Number</label>
                    <p class="text-xl text-gray-800 font-semibold">${reservation.reservationNumber}</p>
                </div>
                <div>
                    <label class="block text-sm font-bold text-gray-500 uppercase">Status</label>
                    <span class="
                    ${reservation.status == 'CONFIRMED' ? 'bg-green-200 text-green-600' : 
                      reservation.status == 'PENDING' ? 'bg-yellow-200 text-yellow-600' : 
                      reservation.status == 'CANCELLED' ? 'bg-red-200 text-red-600' : 'bg-gray-200 text-gray-600'} 
                    py-1 px-3 rounded-full text-sm font-semibold inline-block mt-1">
                        ${reservation.status}
                    </span>
                </div>

                <div class="col-span-1 md:col-span-2 border-t pt-4 mt-2">
                    <h3 class="text-lg font-semibold text-gray-700 mb-4">Guest Information</h3>
                    <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
                        <div>
                            <label class="block text-sm font-bold text-gray-500">Guest Name</label>
                            <p>${reservation.guest.fullName}</p>
                        </div>
                        <div>
                            <label class="block text-sm font-bold text-gray-500">Contact</label>
                            <p>${reservation.guest.contactNumber}</p>
                        </div>
                        <div>
                            <label class="block text-sm font-bold text-gray-500">Email</label>
                            <p>${reservation.guest.email}</p>
                        </div>
                    </div>
                </div>

                <div class="col-span-1 md:col-span-2 border-t pt-4 mt-2">
                    <h3 class="text-lg font-semibold text-gray-700 mb-4">Booking Details</h3>
                    <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
                        <div>
                            <label class="block text-sm font-bold text-gray-500">Room</label>
                            <p>${reservation.room.roomNumber} (${reservation.room.roomType.typeName})</p>
                        </div>
                        <div>
                            <label class="block text-sm font-bold text-gray-500">Dates</label>
                            <p>${reservation.checkInDate} to ${reservation.checkOutDate}</p>
                        </div>
                        <div>
                            <label class="block text-sm font-bold text-gray-500">Guests</label>
                            <p>${reservation.numberOfGuests}</p>
                        </div>
                    </div>
                </div>
            </div>

            <div class="mt-8 flex gap-4 border-t pt-6">
                <a href="${pageContext.request.contextPath}/bill?reservationId=${reservation.reservationId}"
                    class="bg-blue-600 hover:bg-blue-700 text-white px-6 py-2 rounded shadow transition">
                    <i class="fas fa-file-invoice-dollar mr-2"></i>Generate/View Bill
                </a>
                <button onclick="window.print()"
                    class="bg-gray-200 hover:bg-gray-300 text-gray-700 px-6 py-2 rounded shadow transition">
                    <i class="fas fa-print mr-2"></i>Print Details
                </button>
            </div>
        </div>
    </div>

    <jsp:include page="../common/footer.jsp" />
