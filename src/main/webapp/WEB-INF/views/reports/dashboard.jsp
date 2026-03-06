<%@ taglib prefix="c" uri="jakarta.tags.core" %>
    <jsp:include page="../common/header.jsp" />

    <div class="container mx-auto p-6">
        <h1 class="text-3xl font-bold text-gray-800 mb-6">Reports & Analytics</h1>

        <div class="bg-yellow-100 border-l-4 border-yellow-500 text-yellow-700 p-4 mb-8" role="alert">
            <p class="font-bold">Under Construction</p>
            <p>Advanced reporting features are coming soon.</p>
        </div>

        <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
            <div class="bg-white shadow rounded-lg p-6">
                <h3 class="text-xl font-bold mb-4">Occupancy Rate</h3>
                <div class="h-64 bg-gray-100 flex items-center justify-center text-gray-400">
                    Chart Placeholder
                </div>
            </div>

            <div class="bg-white shadow rounded-lg p-6">
                <h3 class="text-xl font-bold mb-4">Revenue Overview</h3>
                <div class="h-64 bg-gray-100 flex items-center justify-center text-gray-400">
                    Chart Placeholder
                </div>
            </div>
        </div>
    </div>

    <jsp:include page="../common/footer.jsp" />
