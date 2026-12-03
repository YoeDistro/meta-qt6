# Qt configuration used by the recipes in meta-qt6.
#
# This file is included for the recipes in this layer by conf/layervars.conf,
# which is parsed after local.conf and the distro configuration.
#
# Layers or distros that need these variables globally or for their own
# recipes can include it with:
#   require ${LAYERDIR_meta-qt6}/conf/qt6-config.inc
#
# layervars.conf skips the include when QT_VERSION is already set, so the
# file is parsed only once per recipe. User tunable settings must still be
# weak defaults, as layervars.conf is parsed after local.conf. Per
# architecture defaults go to the *_DEFAULT variables.

LICENSE_PATH += "${LAYERDIR_meta-qt6}/licenses"

QT_GIT_PROJECT ?= "qt"
QT_GIT ?= "git://code.qt.io"
QT_GIT_PROTOCOL ?= "git"
QT_EDITION ?= "opensource"
QT_VERSION = "6.13.0"

QT_COMMERCIAL_GIT ?= "git://codereview.qt-project.org"
QT_COMMERCIAL_GIT_PROTOCOL ?= "ssh"

QT_COMMERCIAL_MODULES ?= "0"

QTWEBENGINE_SUPPORTED ?= "${QTWEBENGINE_SUPPORTED_DEFAULT}"
QTWEBENGINE_SUPPORTED_DEFAULT = "0"
QTWEBENGINE_SUPPORTED_DEFAULT:libc-musl = "0"
QTWEBENGINE_SUPPORTED_DEFAULT:aarch64 = "${@bb.utils.contains('DISTRO_FEATURES', 'opengl', '1', '0', d)}"
QTWEBENGINE_SUPPORTED_DEFAULT:armv7a = "${@bb.utils.contains('DISTRO_FEATURES', 'opengl', '1', '0', d)}"
QTWEBENGINE_SUPPORTED_DEFAULT:armv7ve = "${@bb.utils.contains('DISTRO_FEATURES', 'opengl', '1', '0', d)}"
QTWEBENGINE_SUPPORTED_DEFAULT:x86-64 = "${@bb.utils.contains('DISTRO_FEATURES', 'opengl', '1', '0', d)}"

QTQUICK3DPHYSICS_SUPPORTED ?= "${QTQUICK3DPHYSICS_SUPPORTED_DEFAULT}"
QTQUICK3DPHYSICS_SUPPORTED_DEFAULT = "0"
QTQUICK3DPHYSICS_SUPPORTED_DEFAULT:aarch64 = "1"
QTQUICK3DPHYSICS_SUPPORTED_DEFAULT:arm = "1"
QTQUICK3DPHYSICS_SUPPORTED_DEFAULT:x86 = "1"
QTQUICK3DPHYSICS_SUPPORTED_DEFAULT:x86-64 = "1"
