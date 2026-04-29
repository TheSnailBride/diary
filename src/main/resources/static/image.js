//
// function DropFile(dropAreaId) {
//     let dropArea = document.getElementById(dropAreaId);
//     let fileInput = dropArea.querySelector('input[type="file"]');
//
//     function preventDefaults(e) {
//         e.preventDefault();
//         e.stopPropagation();
//     }
//
//     function highlight(e) {
//         preventDefaults(e);
//         dropArea.classList.add("highlight");
//     }
//
//     function unhighlight(e) {
//         preventDefaults(e);
//         dropArea.classList.remove("highlight");
//     }
//
//     function handleDrop(e) {
//         unhighlight(e);
//         let dt = e.dataTransfer;
//         let files = dt.files;
//         handleFiles(files);
//     }
//
//     function handleFiles(files) {
//         files = [...files];
//         files.forEach(previewFile);
//     }
//
//     function previewFile(file) {
//         let reader = new FileReader();
//         reader.readAsDataURL(file);
//         reader.onloadend = function () {
//             let img = dropArea.querySelector(".preview");
//             img.src = reader.result;
//             img.style.display = "block";
//             let label = dropArea.querySelector('.file-label');
//             if (label) {
//                 label.style.display = 'none';
//             }
//             let pin = dropArea.querySelector('.pin');
//             if (pin) {
//                 pin.style.display = 'block';
//             }
//         };
//     }
//
//     dropArea.addEventListener("dragenter", highlight, false);
//     dropArea.addEventListener("dragover", highlight, false);
//     dropArea.addEventListener("dragleave", unhighlight, false);
//     dropArea.addEventListener("drop", handleDrop, false);
//
//     fileInput.addEventListener("change", (e) => {
//         let files = e.target.files;
//         handleFiles(files);
//     });
//
//     return {
//         handleFiles
//     };
// }
//
// const dropFile = new DropFile("drop-file");
function DropFile(dropAreaId) {
    let dropArea = document.getElementById(dropAreaId);
    let fileInput = dropArea.querySelector('input[type="file"]');

    function preventDefaults(e) {
        e.preventDefault();
        e.stopPropagation();
    }

    function highlight(e) {
        preventDefaults(e);
        dropArea.classList.add("highlight");
    }

    function unhighlight(e) {
        preventDefaults(e);
        dropArea.classList.remove("highlight");
    }

    function handleDrop(e) {
        unhighlight(e);
        let dt = e.dataTransfer;
        let files = dt.files;
        handleFiles(files);
    }

    function handleFiles(files) {
        files = [...files];
        files.forEach(previewFile);
    }

    function previewFile(file) {
        let reader = new FileReader();
        reader.readAsDataURL(file);
        reader.onloadend = function () {
            let img = dropArea.querySelector(".uploaded-image");
            if (img) {
                img.src = reader.result;
                img.style.display = "block";
                img.style.zIndex = '2';
                console.log("Image loaded: ", img.src);

                let label = dropArea.querySelector('.file-label');
                if (label) {
                    label.style.display = 'none';
                }
                let pin = dropArea.querySelector('.pin');
                if (pin) {
                    pin.style.display = 'block';
                }
                let preview = dropArea.querySelector('.preview');
                if (preview) {
                    preview.style.zIndex = '1';
                }
            } else {
                console.error("Uploaded image element not found");
            }
        };
        reader.onerror = function (error) {
            console.error("Error reading file: ", error);
        };
    }

    dropArea.addEventListener("dragenter", highlight, false);
    dropArea.addEventListener("dragover", highlight, false);
    dropArea.addEventListener("dragleave", unhighlight, false);
    dropArea.addEventListener("drop", handleDrop, false);

    fileInput.addEventListener("change", (e) => {
        let files = e.target.files;
        handleFiles(files);
    });

    return {
        handleFiles
    };
}

const dropFile = new DropFile("drop-file");
