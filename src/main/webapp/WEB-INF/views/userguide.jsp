<%@ page contentType="text/html;charset=UTF-8" %>
    <!DOCTYPE html>
    <html lang="en">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>User Guide - Ocean View Resort</title>
        <script src="https://cdn.tailwindcss.com"></script>
        <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    </head>

    <body class="bg-gray-50 min-h-screen">

        <jsp:include page="common/header.jsp" />

        <div class="container mx-auto px-4 py-8 max-w-5xl">
            <div class="bg-white rounded-xl shadow-lg overflow-hidden">
                <!-- Header Banner -->
                <div class="bg-gradient-to-r from-blue-700 to-blue-500 text-white p-10 text-center">
                    <i class="fas fa-book-open text-5xl mb-4 opacity-90"></i>
                    <h1 class="text-4xl font-extrabold tracking-tight mb-2">System User Guide</h1>
                    <p class="text-blue-100 text-lg max-w-2xl mx-auto">Master the Ocean View Hotel Management System
                        with this comprehensive manual.</p>
                </div>

                <!-- Content Area -->
                <div class="p-8 md:p-12">

                    <!-- Table of Contents -->
                    <div class="bg-blue-50 rounded-lg p-6 mb-10 border border-blue-100">
                        <h3 class="text-xl font-bold text-blue-900 mb-4 flex items-center">
                            <i class="fas fa-list-ul mr-3"></i> Table of Contents
                        </h3>
                        <ul class="grid grid-cols-1 md:grid-cols-2 gap-3 text-blue-700">
                            <li><a href="#dashboard"
                                    class="hover:underline hover:text-blue-900 transition flex items-center"><i
                                        class="fas fa-angle-right mr-2 text-blue-400"></i> The Dashboard</a></li>
                            <li><a href="#reservations"
                                    class="hover:underline hover:text-blue-900 transition flex items-center"><i
                                        class="fas fa-angle-right mr-2 text-blue-400"></i> Managing Reservations</a>
                            </li>
                            <li><a href="#rooms"
                                    class="hover:underline hover:text-blue-900 transition flex items-center"><i
                                        class="fas fa-angle-right mr-2 text-blue-400"></i> Room Availability</a></li>
                            <li><a href="#reports"
                                    class="hover:underline hover:text-blue-900 transition flex items-center"><i
                                        class="fas fa-angle-right mr-2 text-blue-400"></i> Viewing Reports</a></li>
                        </ul>
                    </div>

                    <!-- Sections -->
                    <div class="space-y-12">

                        <section id="dashboard" class="scroll-mt-8">
                            <h2 class="text-2xl font-bold text-gray-800 mb-4 border-b pb-2">1. The Dashboard</h2>
                            <div class="flex items-start">
                                <div
                                    class="bg-blue-100 text-blue-600 rounded-full w-10 h-10 flex items-center justify-center flex-shrink-0 mr-4 mt-1">
                                    <i class="fas fa-columns"></i>
                                </div>
                                <div>
                                    <p class="text-gray-600 leading-relaxed mb-3">
                                        Your central hub. The dashboard provides immediate access to core functions via
                                        action cards.
                                    </p>
                                    <ul class="list-disc list-inside text-gray-600 space-y-1 ml-2">
                                        <li><strong>New Reservation:</strong> Quickly open the booking form.</li>
                                        <li><strong>Reservations:</strong> List all upcoming and active bookings.</li>
                                        <li><strong>Availability:</strong> Check which rooms are open for specific
                                            dates.</li>
                                    </ul>
                                </div>
                            </div>
                        </section>

                        <section id="reservations" class="scroll-mt-8">
                            <h2 class="text-2xl font-bold text-gray-800 mb-4 border-b pb-2">2. Managing Reservations
                            </h2>
                            <div class="flex items-start">
                                <div
                                    class="bg-green-100 text-green-600 rounded-full w-10 h-10 flex items-center justify-center flex-shrink-0 mr-4 mt-1">
                                    <i class="fas fa-calendar-check"></i>
                                </div>
                                <div>
                                    <p class="text-gray-600 leading-relaxed mb-3">
                                        To create a new reservation, click the green "New Reservation" card. You will
                                        need:
                                    </p>
                                    <div
                                        class="bg-gray-50 border-l-4 border-green-500 p-4 rounded text-gray-700 italic mb-4">
                                        Guest Name, Email, Room Selection, and Valid Check-In/Check-Out Dates.
                                    </div>
                                    <p class="text-gray-600 leading-relaxed">
                                        Once created, you can view the reservation by clicking the "View Reservations"
                                        tab where you can update their check-in status or check them out.
                                    </p>
                                </div>
                            </div>
                        </section>

                        <section id="rooms" class="scroll-mt-8">
                            <h2 class="text-2xl font-bold text-gray-800 mb-4 border-b pb-2">3. Room Availability</h2>
                            <div class="flex items-start">
                                <div
                                    class="bg-purple-100 text-purple-600 rounded-full w-10 h-10 flex items-center justify-center flex-shrink-0 mr-4 mt-1">
                                    <i class="fas fa-bed"></i>
                                </div>
                                <div>
                                    <p class="text-gray-600 leading-relaxed mb-3">
                                        The Availability calendar helps you prevent double-booking.
                                    </p>
                                    <p class="text-gray-600 leading-relaxed">
                                        Navigate to the <strong>Availability</strong> tab, select your target dates, and
                                        click the Search button. The system queries the database to cross-reference all
                                        existing bookings and returns only rooms that are entirely free during the
                                        specified window.
                                    </p>
                                </div>
                            </div>
                        </section>

                    </div>

                    <div class="mt-12 pt-6 border-t border-gray-200 text-center">
                        <p class="text-gray-500 text-sm">Ocean View Resort Management System &copy; 2026. Version 1.2.0.
                        </p>
                    </div>
                </div>
            </div>
        </div>

        <style>
            html {
                scroll-behavior: smooth;
            }
        </style>
    </body>

    </html>