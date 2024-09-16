# Recipe created by recipetool
# This is the basis of a recipe and may need further editing in order to be fully functional.
# (Feel free to remove these comments when editing.)

# WARNING: the following LICENSE and LIC_FILES_CHKSUM values are best guesses - it is
# your responsibility to verify that the values are complete and correct.
#
# The following license files were not able to be identified and are
# represented as "Unknown" below, you will need to check them yourself:
#   LICENSE_boost
#
# NOTE: multiple licenses have been detected; they have been separated with &
# in the LICENSE value for now since it is a reasonable assumption that all
# of the licenses apply. If instead there is a choice between the multiple
# licenses then you should change the value to separate the licenses with |
# instead of &. If there is any doubt, check the accompanying documentation
# to determine which situation is applicable.
LICENSE = "MPL-2.0 & Unknown"
LIC_FILES_CHKSUM = "file://LICENSE;md5=815ca599c9df247a0c7f619bab123dad \
                    file://LICENSE_boost;md5=55a0dc970982f51bfe9b4c6ae0a68d1e"

SRC_URI = "git://github.com/COVESA/vsomeip.git;protocol=https;branch=maintain/3.1"

# Modify these as desired
PV = "1.0+git${SRCPV}"
SRCREV = "98eab47b26fe2f4b3a8680b013a5f3c7c04c81ab"

S = "${WORKDIR}/git"

# NOTE: unable to map the following CMake package dependencies: Doxygen
# NOTE: unable to map the following pkg-config dependencies: libsystemd
#       (this is based on recipes that have previously been built and packaged)
# NOTE: the following library dependencies are unknown, ignoring: log
#       (this is based on recipes that have previously been built and packaged)
DEPENDS = " boost dlt-daemon systemd"

PREFERRED_VERSION_boost = "1.74.0"

inherit cmake pkgconfig lib_package gitpkgv

PACKAGES:remove = "${PN}-bin"
FILES:${PN} += "${bindir}/vsomeipd ${sysconfdir}/${BPN}"
FILES:${PN}-dev += "${libdir}/cmake"

BBCLASSEXTEND = "nativesdk"

do_install:append() {
    mv ${D}/usr/etc ${D}
}



