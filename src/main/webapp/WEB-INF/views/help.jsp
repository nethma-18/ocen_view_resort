<%@ page contentType="text/html;charset=UTF-8" %>
    <!DOCTYPE html>
    <html lang="en">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Help & Support - Ocean View Resort</title>
        <script src="https://cdn.tailwindcss.com"></script>
        <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    </head>

    <body class="bg-gray-100 min-h-screen">

        <jsp:include page="common/header.jsp" />

        <div class="container mx-auto px-4 py-12 max-w-4xl">
            <div class="text-center mb-10">
                <h1 class="text-4xl font-bold text-gray-800 mb-4">How can we help you today?</h1>
                <p class="text-xl text-gray-600">Find answers or get in touch with our IT support team.</p>
            </div>

            <div class="grid grid-cols-1 md:grid-cols-2 gap-8 mb-12">
                <!-- FAQ Section -->
                <div class="bg-white rounded-lg shadow-md p-8 border-t-4 border-blue-500">
                    <div class="flex items-center mb-6">
                        <i class="fas fa-question-circle text-3xl text-blue-500 mr-4"></i>
                        <h2 class="text-2xl font-bold text-gray-800">Frequently Asked Questions</h2>
                    </div>
                    <div class="space-y-4">
                        <details class="group border-b border-gray-200 pb-4">
                            <summary
                                class="flex justify-between items-center font-medium cursor-pointer list-none text-gray-700">
                                <span>How do I create a new reservation?</span>
                                <span class="transition group-open:rotate-180">
                                    <i class="fas fa-chevron-down"></i>
                                </span>
                            </summary>
                            <p class="text-gray-600 mt-3 group-open:animate-fadeIn">
                                Click on the "New Reservation" card on your dashboard, fill in the guest and room
                                details, then click save.
                            </p>
                        </details>
                        <details class="group border-b border-gray-200 pb-4">
                            <summary
                                class="flex justify-between items-center font-medium cursor-pointer list-none text-gray-700">
                                <span>I forgot my password, what do I do?</span>
                                <span class="transition group-open:rotate-180">
                                    <i class="fas fa-chevron-down"></i>
                                </span>
                            </summary>
                            <p class="text-gray-600 mt-3 group-open:animate-fadeIn">
                                Currently, password resets must be done manually by an IT Administrator. Please contact
                                IT support.
                            </p>
                        </details>
                    </div>
                </div>

                <!-- Contact Section -->
                <div class="bg-white rounded-lg shadow-md p-8 border-t-4 border-green-500">
                    <div class="flex items-center mb-6">
                        <i class="fas fa-headset text-3xl text-green-500 mr-4"></i>
                        <h2 class="text-2xl font-bold text-gray-800">IT Support Desk</h2>
                    </div>
                    <p class="text-gray-600 mb-6">If you are experiencing system issues or require administrative
                        privileges, please contact our support team directly.</p>
                    <div class="space-y-3">
                        <div class="flex items-center text-gray-700">
                            <i class="fas fa-phone w-6 text-center text-gray-400"></i>
                            <span>Ext: 5500 (Internal Only)</span>
                        </div>
                        <div class="flex items-center text-gray-700">
                            <i class="fas fa-envelope w-6 text-center text-gray-400"></i>
                            <span><a href="mailto:it-support@oceanview.com"
                                    class="text-blue-600 hover:underline">it-support@oceanview.com</a></span>
                        </div>
                        <div class="flex items-center text-gray-700">
                            <i class="fas fa-clock w-6 text-center text-gray-400"></i>
                            <span>Available 24/7 for critical emergencies.</span>
                        </div>
                    </div>
                </div>
            </div>

            <div class="text-center mt-8">
                <a href="${pageContext.request.contextPath}/dashboard"
                    class="inline-flex items-center justify-center px-6 py-3 border border-transparent text-base font-medium rounded-md text-white bg-blue-600 hover:bg-blue-700 shadow transition-colors duration-200">
                    <i class="fas fa-arrow-left mr-2"></i> Return to Dashboard
                </a>
            </div>
        </div>

        <style>
            @keyframes fadeIn {
                from {
                    opacity: 0;
                    transform: translateY(-10px);
                }

                to {
                    opacity: 1;
                    transform: translateY(0);
                }
            }

            .animate-fadeIn {
                animation: fadeIn 0.3s ease-out forwards;
            }
        </style>
    </body>

    </html>