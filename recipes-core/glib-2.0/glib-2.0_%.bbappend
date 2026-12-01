# glib 2.90.2 builds glib/tests/string.c with -Werror=sign-conversion also for
# clang. On targets where char is unsigned (e.g. aarch64) the 'tests'
# PACKAGECONFIG (enabled by ptest) then fails do_compile:
#   string.c:351: error: implicit conversion changes signedness: 'int' to 'gchar'
# Fixed upstream in glib 2.91.0; drop this append once oe-core has it.
FILESEXTRAPATHS:prepend := "${THISDIR}/glib-2.0:"

SRC_URI += "file://0001-Wsign-conversion-warning-on-arm64-OpenBSD-in-GString.patch"
