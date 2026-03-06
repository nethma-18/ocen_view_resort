<jsp:include page="common/header.jsp" />

<div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
    <!-- Card 1: New Reservation -->
    <a href="${pageContext.request.contextPath}/reservation?action=new"
        class="transform hover:scale-105 transition duration-300">
        <div class="bg-white rounded-lg shadow-lg p-6 flex items-center space-x-4 border-l-4 border-blue-500">
            <div class="bg-blue-100 p-3 rounded-full text-blue-500">
                <i class="fas fa-plus fa-2x"></i>
            </div>
            <div>
                <h3 class="text-xl font-bold text-gray-800">New Reservation</h3>
                <p class="text-gray-500">Create a new booking</p>
            </div>
        </div>
    </a>

    <!-- Card 2: View Reservations -->
    <a href="${pageContext.request.contextPath}/reservation?action=list"
        class="transform hover:scale-105 transition duration-300">
        <div class="bg-white rounded-lg shadow-lg p-6 flex items-center space-x-4 border-l-4 border-green-500">
            <div class="bg-green-100 p-3 rounded-full text-green-500">
                <i class="fas fa-list fa-2x"></i>
            </div>
            <div>
                <h3 class="text-xl font-bold text-gray-800">Reservations</h3>
                <p class="text-gray-500">View and manage bookings</p>
            </div>
        </div>
    </a>

    <!-- Card 3: Room Availability -->
    <a href="${pageContext.request.contextPath}/room?action=availability"
        class="transform hover:scale-105 transition duration-300">
        <div class="bg-white rounded-lg shadow-lg p-6 flex items-center space-x-4 border-l-4 border-purple-500">
            <div class="bg-purple-100 p-3 rounded-full text-purple-500">
                <i class="fas fa-calendar-alt fa-2x"></i>
            </div>
            <div>
                <h3 class="text-xl font-bold text-gray-800">Availability</h3>
                <p class="text-gray-500">Check room status</p>
            </div>
        </div>
    </a>

    <!-- Card 4: Reports -->
    <a href="${pageContext.request.contextPath}/reports" class="transform hover:scale-105 transition duration-300">
        <div class="bg-white rounded-lg shadow-lg p-6 flex items-center space-x-4 border-l-4 border-yellow-500">
            <div class="bg-yellow-100 p-3 rounded-full text-yellow-500">
                <i class="fas fa-chart-line fa-2x"></i>
            </div>
            <div>
                <h3 class="text-xl font-bold text-gray-800">Reports</h3>
                <p class="text-gray-500">View occupancy & revenue</p>
            </div>
        </div>
    </a>
</div>

<div class="mt-10">
    <h2 class="text-2xl font-bold mb-4 text-gray-800">Recent Activity</h2>
    <div class="bg-white shadow rounded-lg overflow-hidden">
        <c:choose>
            <c:when test="${not empty recentActivity}">
                <ul class="divide-y divide-gray-200">
                    <c:forEach var="activity" items="${recentActivity}">
                        <li class="p-4 hover:bg-gray-50 transition">
                            <div class="flex items-center space-x-4">
                                <div class="flex-shrink-0">
                                    <div class="bg-blue-100 p-2 rounded-full text-blue-500">
                                        <i class="fas fa-calendar-check"></i>
                                    </div>
                                </div>
                                <div class="flex-1 min-w-0">
                                    <p class="text-sm font-medium text-gray-900 truncate">
                                        New reservation by <span class="font-bold">${activity.guest.fullName}</span>
                                    </p>
                                    <p class="text-sm text-gray-500 truncate">
                                        Room: ${activity.room.roomNumber} &bull; Check-in: ${activity.checkInDate}
                                    </p>
                                </div>
                                <div class="inline-flex items-center">
                                    <a href="${pageContext.request.contextPath}/reservation?action=view&id=${activity.reservationId}"
                                        class="text-sm font-semibold text-blue-600 hover:text-blue-800">
                                        View
                                    </a>
                                </div>
                            </div>
                        </li>
                    </c:forEach>
                </ul>
            </c:when>
            <c:otherwise>
                <p class="text-gray-500 text-center py-4">No recent activity to display.</p>
            </c:otherwise>
        </c:choose>
    </div>
</div>

<jsp:include page="common/footer.jsp" />