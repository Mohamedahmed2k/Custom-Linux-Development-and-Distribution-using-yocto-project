#1. include base image --->
#1/ poky.
#2. BSP.


require recipes-core/images/rpi-test-image.bb

#2. set of local variables.

SUMMARY="IVI Testing Image that include rpi func + Hellowrold package recipe."

inherit audio

#3. IMAGE_INSTALL
IMAGE_INSTALL:append=" helloworld openssh nano rpiplay scrcpy"





IMAGE_FEATURES:append=" debug-tweaks"