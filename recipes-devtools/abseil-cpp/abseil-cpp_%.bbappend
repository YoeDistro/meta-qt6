FILESEXTRAPATHS:prepend := "${THISDIR}/${BPN}:"

# Backport for MinGW hosts, fixed upstream after 20260817.0.
# Only applied to abseil-cpp 20260817.x (Yocto master); blacksail ships
# 20260526.0 where the patch does not apply.
SRC_URI:append:mingw32 = "${@' file://0001-cctz-Define-O_NONBLOCK-to-0-when-the-platform-does-n.patch' if d.getVar('PV').startswith('20260817') else ''}"
