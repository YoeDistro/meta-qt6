LICENSE = "Apache-2.0 AND BSD-3-Clause AND MPL-2.0 AND (GFDL-1.3-no-invariants-only AND (GPL-2.0-only OR GPL-3.0-only OR LGPL-3.0-only) AND (GPL-3.0-only OR LGPL-3.0-only) AND GPL-3.0-only WITH Qt-GPL-exception-1.0 OR LicenseRef-The-Qt-Company-Commercial)"
LIC_FILES_CHKSUM = " \
    file://LICENSES/BSD-3-Clause.txt;md5=cb40fa7520502d8c7a3aea47cae1316c \
    file://LICENSES/GFDL-1.3-no-invariants-only.txt;md5=a22d0be1ce2284b67950a4d1673dd1b0 \
    file://LICENSES/GPL-2.0-only.txt;md5=b234ee4d69f5fce4486a80fdaf4a4263 \
    file://LICENSES/GPL-3.0-only.txt;md5=d32239bcb673463ab874e80d47fae504 \
    file://LICENSES/LGPL-3.0-only.txt;md5=e6a600fd5e1d9cbde2d983680233ad02 \
    file://LICENSES/LicenseRef-Qt-Commercial.txt;md5=40a1036f91cefc0e3fabad241fb5f187 \
    file://LICENSES/Qt-GPL-exception-1.0.txt;md5=9a13522cd91a88fba784baf16ea66af8 \
    file://src/3rdparty/resonance-audio/LICENSE;md5=3b83ef96387f14655fc854ddc3c6bd57 \
    file://src/3rdparty/eigen/COPYING.APACHE;md5=8de23b8e93c63005353056b2475e9aa5 \
    file://src/3rdparty/eigen/COPYING.BSD;md5=2dd0510ee95e59ca28834b875bc96596 \
    file://src/3rdparty/eigen/COPYING.MINPACK;md5=71d91b0f75ce79a75d3108a72bef8116 \
    file://src/3rdparty/eigen/COPYING.MPL2;md5=48a3fe23ed1353e0995dadfda05ffdb6 \
    file://src/3rdparty/pffft/LICENSE;md5=0f39e43e9bc20e7e103e54750e1ec3a2 \
"

inherit qt6-cmake

include recipes-qt/qt6/qt6-git.inc
include recipes-qt/qt6/qt6.inc

SRC_URI += "file://0001-tests-fix-qdmabufvideobuffer-build-without-linux_dma.patch"

DEPENDS += "qtbase qtshadertools qtshadertools-native"

PACKAGECONFIG ?= "\
    ${@'ffmpeg' if bb.utils.contains_any('LICENSE_FLAGS_ACCEPTED','commercial commercial_ffmpeg',True,False,d) \
        and bb.utils.contains_any('DISTRO_FEATURES','pipewire pulseaudio',True,False,d) else ''} \
    ${@bb.utils.contains('DISTRO_FEATURES','pipewire','pipewire', \
        bb.utils.contains('DISTRO_FEATURES','pulseaudio','pulseaudio','alsa',d),d)} \
    gstreamer qml spatialaudio spatialaudio_quick3d"

PACKAGECONFIG[alsa] = "-DFEATURE_alsa=ON,-DFEATURE_alsa=OFF,alsa-lib"
PACKAGECONFIG[ffmpeg] = "-DFEATURE_ffmpeg=ON,-DFEATURE_ffmpeg=OFF,ffmpeg"
PACKAGECONFIG[gstreamer] = "-DFEATURE_gstreamer=ON,-DFEATURE_gstreamer=OFF,gstreamer1.0 gstreamer1.0-plugins-base gstreamer1.0-plugins-bad"
PACKAGECONFIG[gstreamer_qt_api] = "-DFEATURE_gstreamer_qt_api=ON,-DFEATURE_gstreamer_qt_api=OFF"
PACKAGECONFIG[pulseaudio] = "-DFEATURE_pulseaudio=ON,-DFEATURE_pulseaudio=OFF,libpulse"
PACKAGECONFIG[pipewire] = "-DFEATURE_pipewire=ON,-DFEATURE_pipewire=OFF,pipewire"
PACKAGECONFIG[qml] = ",,qtdeclarative qtdeclarative-native"
PACKAGECONFIG[spatialaudio] = "-DFEATURE_spatialaudio=ON,-DFEATURE_spatialaudio=OFF"
PACKAGECONFIG[spatialaudio_quick3d] = "-DFEATURE_spatialaudio_quick3d=ON,-DFEATURE_spatialaudio_quick3d=OFF,qtquick3d qtquick3d-native"
PACKAGECONFIG[vaapi] = "-DFEATURE_vaapi=ON,-DFEATURE_vaapi=OFF,libva"

QT_DEFAULT_MEDIA_BACKEND ?= "${@bb.utils.contains('PACKAGECONFIG', 'gstreamer', 'gstreamer', 'ffmpeg', d)}"
EXTRA_OECMAKE += "-DQT_DEFAULT_MEDIA_BACKEND=${QT_DEFAULT_MEDIA_BACKEND}"
