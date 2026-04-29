

document.addEventListener('DOMContentLoaded', function() {
    var today = new Date();
    var date = new Date();
    var selectedCell = null;

    function prevCalendar() {
        today = new Date(today.getFullYear(), today.getMonth() - 1, today.getDate());
        buildCalendar();
    }

    function nextCalendar() {
        today = new Date(today.getFullYear(), today.getMonth() + 1, today.getDate());
        buildCalendar();
    }

    function buildCalendar() {
        var doMonth = new Date(today.getFullYear(), today.getMonth(), 1);
        var lastDate = new Date(today.getFullYear(), today.getMonth() + 1, 0);
        var tbCalendar = document.getElementById("calendar");
        var tbCalendarYM = document.getElementById("tbCalendarYM");
        tbCalendarYM.innerHTML = today.getFullYear() + "년 " + (today.getMonth() + 1) + "월";

        while (tbCalendar.rows.length > 2) {
            tbCalendar.deleteRow(tbCalendar.rows.length - 1);
        }

        var row = tbCalendar.insertRow();
        var cnt = 0;

        for (var i = 0; i < doMonth.getDay(); i++) {
            var cell = row.insertCell();
            cnt = cnt + 1;
        }

        for (var i = 1; i <= lastDate.getDate(); i++) {
            var cell = row.insertCell();
            cell.innerHTML = `<button type="button" class="date-btn" onclick="dateClick(this, ${today.getFullYear()}, ${today.getMonth() + 1}, ${i})">${i}</button>`;
            cnt = cnt + 1;

            if (cnt % 7 == 1) {
                cell.innerHTML = `<button type="button" class="date-btn" style="color:#F79DC2;" onclick="dateClick(this, ${today.getFullYear()}, ${today.getMonth() + 1}, ${i})">${i}</button>`;
            }
            if (cnt % 7 == 0) {
                cell.innerHTML = `<button type="button" class="date-btn" style="color:skyblue;" onclick="dateClick(this, ${today.getFullYear()}, ${today.getMonth() + 1}, ${i})">${i}</button>`;
                row = tbCalendar.insertRow();
            }

            if (today.getFullYear() == date.getFullYear() && today.getMonth() == date.getMonth() && i == date.getDate()) {
                cell.bgColor = "#dbdbdb";
            }
        }
    }

    function dateClick(btn, year, month, day) {
        if (selectedCell) {
            selectedCell.style.backgroundColor = "";
        }
        selectedCell = btn.parentNode;
        selectedCell.style.backgroundColor = "#dbdbdb";

        // 폼에 값을 설정하고 제출
        var formattedDate = `${year}-${month.toString().padStart(2, '0')}-${day.toString().padStart(2, '0')}`;
        document.getElementById("formDate").value = formattedDate;
        console.log("Selected Date: " + formattedDate);  // 디버그용 로그 추가
        var actionUrl = `/diary/${formattedDate}`;
        document.getElementById("dateForm").action = actionUrl;
        document.getElementById("dateForm").submit();
    }

    buildCalendar();

    // 글로벌하게 함수들을 window 객체에 연결
    window.prevCalendar = prevCalendar;
    window.nextCalendar = nextCalendar;
    window.dateClick = dateClick;
});
