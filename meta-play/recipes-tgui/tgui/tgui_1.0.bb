# Recipe created by recipetool
# This is the basis of a recipe and may need further editing in order to be fully functional.
# (Feel free to remove these comments when editing.)

# WARNING: the following LICENSE and LIC_FILES_CHKSUM values are best guesses - it is
# your responsibility to verify that the values are complete and correct.
#
# The following license files were not able to be identified and are
# represented as "Unknown" below, you will need to check them yourself:
#   include/TGUI/extlibs/Aurora/License.txt
#   include/TGUI/extlibs/glad/LICENSE
#   include/TGUI/extlibs/nanosvg/LICENSE.txt
#   include/TGUI/extlibs/stb/LICENSE
#   license.txt
#   src/Backends/SDL/cmake_modules/Copyright.txt
#   tests/resources/DejaVuSansLicense.txt
LICENSE = "Unknown"
LIC_FILES_CHKSUM = "file://include/TGUI/extlibs/Aurora/License.txt;md5=379511b9d2cf680a4aa3fe867a435726 \
                    file://include/TGUI/extlibs/glad/LICENSE;md5=988d8ff8c4cdcd0e77d78218450c59e2 \
                    file://include/TGUI/extlibs/nanosvg/LICENSE.txt;md5=77269fb4c2683367c2de2d42ccf2d235 \
                    file://include/TGUI/extlibs/stb/LICENSE;md5=fb994481c55623ef338885280e676f3b \
                    file://license.txt;md5=7f00e9d6fa267b639075a0bb65db884e \
                    file://src/Backends/SDL/cmake_modules/Copyright.txt;md5=a99478e9a7c162d1d093db493bea9023 \
                    file://tests/resources/DejaVuSansLicense.txt;md5=0468a2f92d7e1f6ab236c14502271571"

SRC_URI = "git://github.com/texus/TGUI.git;protocol=https;branch=0.9"

# Modify these as desired
PV = "1.0+git${SRCPV}"
SRCREV = "c638b49f100cd9264aa63aaa69958c3e2918eeb4"

S = "${WORKDIR}/git"

# NOTE: unable to map the following CMake package dependencies: SFML Doxygen SDL2_ttf
DEPENDS = "libsdl2 virtual/libgl libx11 sfml"

inherit cmake

# Specify any options you want to pass to cmake using EXTRA_OECMAKE:
EXTRA_OECMAKE = ""

FILES_${PN} += "\
    /usr/share/tgui-0.9/themes \
    /usr/share/tgui-0.9/gui-builder \
"
PACKAGES += "${PN}-gui-builder ${PN}-themes"

FILES_${PN}-gui-builder = "/usr/share/tgui-0.9/gui-builder"
FILES_${PN}-themes = "/usr/share/tgui-0.9/themes"


