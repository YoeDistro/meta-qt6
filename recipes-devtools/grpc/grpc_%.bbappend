FILESEXTRAPATHS:prepend := "${THISDIR}/${BPN}:"

# gRPC 1.60.1 (scarthgap) misses an include in a source file built only for
# Windows. Newer versions have the fix, and older ones lack the file.
SRC_URI:append:mingw32 = "${@' file://0001-Fix-Abseil-usage-in-windows-directory_reader.patch' if d.getVar('PV') == '1.60.1' else ''}"
