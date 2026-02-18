$(document).ready(function(){
    //show all users on UI
    function showAllUsers(){
        $.ajax({
            url : "controller",
            type : "POST",
            data : {action : "view"},
            success : function(result){
                $("#tbody").html(result)
            }
        })
    }
    showAllUsers();

//insert

    $("#btnadd").click(function (e) {
        e.preventDefault();

        let uid = $("#uid").val(); // empty = insert, filled = update
        let uname = $("#nameid").val();
        let uemail = $("#emailid").val();
        let uage = $("#ageid").val();
        let ugender = $("#genderid").val();

        let actionType = (uid === "") ? "insert" : "update";

        let dataobj = {
            id: uid,
            name: uname,
            email: uemail,
            age: uage,
            gender: ugender,
            action: actionType
        };

        $.ajax({
            url: "controller",
            type: "POST",
            data: dataobj,
            success: function (data) {
                $("#msg").html(data).show();
                $("#myform").trigger("reset");
                //$("#uid").val(""); // reset ID
                showAllUsers();
            }
        });
    });



//delete
    $("tbody").on("click",".delete",function(e){
        e.preventDefault()
        let uid = $(this).attr("data-uid")
        $.ajax({
            url : "controller",
            type : "POST",
            data : {id : uid, action: "delete"},
            success : function(data){
                $("#msg").html(data).show();
                showAllUsers()
            }
        })
    })


//edit
    $("tbody").on("click",".edit",function(e){
        e.preventDefault()
        let uid = $(this).attr("data-uid")
        $.ajax({
            url : "controller",
            type : "POST",
            dataType : "json",
            data : {id : uid, action : "edit"},
            success : function(data){
                $("#uid").val(data.id);
                $("#nameid").val(data.name);
                $("#emailid").val(data.email);
                $("#ageid").val(data.age);
                $("#genderid").val(data.gender);
            }
        })
    })



})