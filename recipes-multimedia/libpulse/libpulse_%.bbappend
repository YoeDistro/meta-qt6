# The oss-output meson option defaults to auto, so padsp is built whenever
# sys/soundcard.h is found. padsp.c undefines _FILE_OFFSET_BITS, which breaks
# the build on 32-bit targets where _TIME_BITS=64 is set.
PACKAGECONFIG[oss-output] = "-Doss-output=enabled,-Doss-output=disabled"
