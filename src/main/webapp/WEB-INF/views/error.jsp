<%@ page contentType="text/html;charset=UTF-8" isErrorPage="true" %>
    <!DOCTYPE html>
    <html lang="en">

    <head>
        <meta charset="UTF-8">
        <title>Error - Ocean View Resort</title>
        <script src="https://cdn.tailwindcss.com"></script>
        <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    </head>

    <body class="bg-gray-100 h-screen flex items-center justify-center">

        <div class="bg-white p-8 rounded-lg shadow-xl text-center max-w-lg">
            <div class="text-red-500 mb-6">
                <i class="fas fa-exclamation-triangle fa-4x"></i>
            </div>
            <h1 class="text-2xl font-bold text-gray-800 mb-4">Oops! Something went wrong.</h1>

            <div
                class="bg-red-50 border border-red-200 text-red-700 px-4 py-3 rounded relative mb-6 text-left overflow-auto max-h-40">
                <strong class="font-bold">Error Details:</strong>
                <span class="block sm:inline">
                    ${requestScope.error}
                    <%= exception !=null ? exception.getMessage() : "" %>
                </span>
            </div>

            <a href="${pageContext.request.contextPath}/dashboard"
                class="bg-blue-600 hover:bg-blue-700 text-white font-bold py-2 px-6 rounded transition">
                Return to Dashboard
            </a>
        </div>

    </body>

    </html>
