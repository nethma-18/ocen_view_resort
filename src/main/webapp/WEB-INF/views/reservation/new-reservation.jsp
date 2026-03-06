<%@ taglib prefix="c" uri="jakarta.tags.core" %>
    <jsp:include page="../common/header.jsp" />

    <div class="max-w-4xl mx-auto bg-white shadow-lg rounded-lg p-8">
        <h2 class="text-2xl font-bold mb-6 text-gray-800">New Reservation</h2>

        <c:if test="${not empty error}">
            <div class="bg-red-100 border-l-4 border-red-500 text-red-700 p-4 mb-6" role="alert">
                <p>${error}</p>
            </div>
        </c:if>

        <form action="${pageContext.request.contextPath}/reservation" method="post" id="reservationForm">
            <!-- Guest Details -->
            <h3 class="text-lg font-semibold mb-4 border-b pb-2 text-gray-700">Guest Information</h3>
            <div class="grid grid-cols-1 md:grid-cols-2 gap-6 mb-6">
                <div>
                    <label class="block text-gray-700 text-sm font-bold mb-2">Guest Name</label>
                    <input type="text" name="guestName" required class="input-field" placeholder="Full Name">
                </div>
                <div>
                    <label class="block text-gray-700 text-sm font-bold mb-2">Contact Number</label>
                    <input type="text" name="contact" required class="input-field" placeholder="+1234567890">
                </div>
                <div>
                    <label class="block text-gray-700 text-sm font-bold mb-2">Email</label>
                    <input type="email" name="email" class="input-field" placeholder="email@example.com">
                </div>
                <div>
                    <label class="block text-gray-700 text-sm font-bold mb-2">Address</label>
                    <input type="text" name="address" class="input-field" placeholder="City, Country">
                </div>
            </div>

            <!-- Reservation Details -->
            <h3 class="text-lg font-semibold mb-4 border-b pb-2 text-gray-700">Booking Details</h3>
            <div class="grid grid-cols-1 md:grid-cols-2 gap-6 mb-6">
                <div>
                    <label class="block text-gray-700 text-sm font-bold mb-2">Check-In Date</label>
                    <input type="date" name="checkInDate" id="checkInDate" value="${param.checkIn}" required class="input-field">
                </div>
                <div>
                    <label class="block text-gray-700 text-sm font-bold mb-2">Check-Out Date</label>
                    <input type="date" name="checkOutDate" id="checkOutDate" value="${param.checkOut}" required class="input-field">
                </div>
                <div>
                    <label class="block text-gray-700 text-sm font-bold mb-2">Room Number (ID)</label>
                    <input type="number" name="roomId" required class="input-field" value="${param.roomId}" placeholder="Enter Room ID for now">
                    <p class="text-xs text-gray-500 mt-1">Use 'Room Availability' to find ID first.</p>
                </div>
                <div>
                    <label class="block text-gray-700 text-sm font-bold mb-2">Number of Guests</label>
                    <input type="number" name="numGuests" value="1" min="1" required class="input-field">
                </div>
            </div>

            <div class="mb-6">
                <label class="block text-gray-700 text-sm font-bold mb-2">Special Requests</label>
                <textarea name="specialRequests" class="input-field h-24"
                    placeholder="Any special requirements..."></textarea>
            </div>

            <div class="flex justify-end">
                <a href="${pageContext.request.contextPath}/dashboard"
                    class="bg-gray-500 hover:bg-gray-600 text-white font-bold py-2 px-4 rounded mr-2">
                    Cancel
                </a>
                <button type="submit" class="bg-blue-600 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded">
                    Confirm Booking
                </button>
            </div>
        </form>
    </div>

    <script>
        // Simple client-side date validation
        function validateDates() {
            const checkInInput = document.getElementById('checkInDate');
            const checkOutInput = document.getElementById('checkOutDate');
            
            const checkIn = checkInInput.value;
            const checkOut = checkOutInput.value;
            
            if (checkIn && checkOut && checkOut <= checkIn) {
                alert('Check-out date must be after check-in date');
                checkOutInput.value = '';
            }
        }
        
        document.getElementById('checkInDate').addEventListener('change', validateDates);
        document.getElementById('checkOutDate').addEventListener('change', validateDates);
    </script>

    <jsp:include page="../common/footer.jsp" />
