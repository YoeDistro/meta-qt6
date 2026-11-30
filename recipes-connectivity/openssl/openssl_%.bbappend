# The SDK build also builds the runtime dependencies of openssl packages it does
# not install, and nativesdk-perl (via gdbm) does not build for mingw32.
# Perl is only needed by c_rehash and the misc scripts, unused in a Windows SDK.
RDEPENDS:${PN}-misc:remove:mingw32 = "perl"
