<%@ taglib prefix="c" uri="jakarta.tags.core" %>
    <jsp:include page="../common/header.jsp" />

    <div class="container mx-auto p-6 max-w-4xl">
        <div class="flex justify-between items-center mb-6 no-print">
            <h1 class="text-3xl font-bold text-gray-800">Invoice</h1>
            <div class="space-x-2">
                <a href="${pageContext.request.contextPath}/reservation?action=view&id=${bill.reservation.reservationNumber}"
                    class="text-blue-500 hover:text-blue-700">
                    Back to Reservation
                </a>
            </div>
        </div>

        <div class="bg-white shadow-lg rounded-lg p-8 border" id="printableArea">
            <!-- Invoice Header -->
            <div class="flex justify-between border-b pb-8 mb-8">
                <div>
                    <h1 class="text-2xl font-bold text-blue-600 uppercase tracking-wide">Invoice</h1>
                    <p class="text-gray-600">Bill ID: #${bill.billId}</p>
                    <p class="text-gray-600">Date: ${bill.billDate}</p>
                </div>
                <div class="text-right">
                    <h2 class="text-xl font-bold text-gray-800">Ocean View Resort</h2>
                    <p class="text-gray-600">123 Beachside Avenue</p>
                    <p class="text-gray-600">Colombo, Sri Lanka</p>
                    <p class="text-gray-600">info@oceanview.com</p>
                </div>
            </div>

            <!-- Bill To -->
            <div class="mb-8">
                <h3 class="text-lg font-bold text-gray-700 mb-2">Bill To:</h3>
                <p class="text-gray-800 font-semibold">${bill.reservation.guest.fullName}</p>
                <p class="text-gray-600">Res Number: ${bill.reservation.reservationNumber}</p>
            </div>

            <!-- Table -->
            <table class="w-full mb-8">
                <thead>
                    <tr class="border-b-2 border-gray-300">
                        <th class="text-left py-2 text-gray-600 font-bold uppercase">Description</th>
                        <th class="text-right py-2 text-gray-600 font-bold uppercase">Amount (LKR)</th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td class="py-4 border-b text-gray-700">Room Charges (${bill.totalNights} Nights)</td>
                        <td class="py-4 border-b text-right text-gray-700">${bill.roomCharges}</td>
                    </tr>
                    <tr>
                        <td class="py-4 border-b text-gray-700">Service Charges (10%)</td>
                        <td class="py-4 border-b text-right text-gray-700">${bill.serviceCharges}</td>
                    </tr>
                    <tr>
                        <td class="py-4 border-b text-gray-700">Tax (12%)</td>
                        <td class="py-4 border-b text-right text-gray-700">${bill.taxAmount}</td>
                    </tr>
                    <c:if test="${bill.discount > 0}">
                        <tr>
                            <td class="py-4 border-b text-green-600">Discount</td>
                            <td class="py-4 border-b text-right text-green-600">-${bill.discount}</td>
                        </tr>
                    </c:if>
                </tbody>
            </table>

            <!-- Total -->
            <div class="flex justify-end">
                <div class="w-1/2 border-t-2 border-gray-300 pt-4">
                    <div class="flex justify-between items-center">
                        <span class="text-2xl font-bold text-gray-800">Total</span>
                        <span class="text-2xl font-bold text-blue-600">${bill.totalAmount}</span>
                    </div>
                </div>
            </div>

            <div class="mt-8 text-center text-gray-500 text-sm">
                <p>Thank you for staying with Ocean View Resort!</p>
            </div>
        </div>

        <div class="mt-8 flex justify-end gap-4 no-print">
            <button onclick="window.print()"
                class="bg-gray-600 hover:bg-gray-700 text-white font-bold py-2 px-6 rounded shadow">
                <i class="fas fa-print mr-2"></i> Print
            </button>
            <a href="${pageContext.request.contextPath}/bill?action=download&billId=${bill.billId}"
                class="bg-blue-600 hover:bg-blue-700 text-white font-bold py-2 px-6 rounded shadow">
                <i class="fas fa-file-pdf mr-2"></i> Download PDF
            </a>
        </div>
    </div>

    <style>
        @media print {
            .no-print {
                display: none !important;
            }

            body {
                background-color: white;
            }

            #printableArea {
                box-shadow: none;
                border: none;
            }
        }
    </style>

    <jsp:include page="../common/footer.jsp" />
