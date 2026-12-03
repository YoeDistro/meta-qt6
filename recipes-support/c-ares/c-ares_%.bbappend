# meta-mingw wrynose appends these options without separating spaces (fixed
# upstream in meta-mingw bab5f06), gluing them onto -DCARES_BUILD_TESTS=OFF from
# PACKAGECONFIG. CMake then reads CARES_BUILD_TESTS as true and requires GTest.
EXTRA_OECMAKE:remove:mingw32 = "-DCARES_BUILD_TESTS=OFF-DCARES_SHARED=OFF-DCARES_STATIC=ON"
EXTRA_OECMAKE:append:mingw32 = " -DCARES_BUILD_TESTS=OFF -DCARES_SHARED=OFF -DCARES_STATIC=ON"
