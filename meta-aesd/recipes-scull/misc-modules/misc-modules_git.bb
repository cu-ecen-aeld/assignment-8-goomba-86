# Recipe created by recipetool
# This is the basis of a recipe and may need further editing in order to be fully functional.
# (Feel free to remove these comments when editing.)

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

inherit module

SRC_URI = "git://git@github.com/cu-ecen-aeld/assignment-7-goomba-86.git;protocol=ssh;branch=main \
           file://0001-Remove-unnecessary-components-from-Makefile.patch \
           file://misc-modules \
           "

# Modify these as desired
PV = "1.0+git${SRCPV}"
SRCREV = "412e0ed6c45c35d98deed002eb457a1069662fb3"

S = "${WORKDIR}/git"

inherit update-rc.d
INITSCRIPT_NAME = "misc-modules"

EXTRA_OEMAKE:append:task-install = " -C ${STAGING_KERNEL_DIR} M=${S}/misc-modules"
EXTRA_OEMAKE += "KERNELDIR=${STAGING_KERNEL_DIR}"

RPROVIDES:${PN} += "kernel-module-misc-modules"

FILES:${PN} += "/etc/*"

do_install:append () {
  install -d ${D}${sysconfdir}/init.d
  install -m 0755 ${WORKDIR}/misc-modules ${D}${sysconfdir}/init.d/
}

