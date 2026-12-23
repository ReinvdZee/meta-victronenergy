include gui-v2.inc

# TEMP: the extension manager changes are not yet in an official
# GUIv2 release; the zip is the release of the tag on the fork.
SRC_URI = " \
	https://github.com/nmbath/gui-v2/releases/download/v1.4.9-extension-manager7/venus-webassembly.zip;downloadfilename=venus-webassembly-v1.4.9-extension-manager7.zip \
	file://calc-gui-v2-wasm-sha26.sh \
	file://localsettings \
"
SRC_URI[sha256sum] = "24ed2fbdecc4d6576871696cc216146abdb2c9c88d00087b05a7c7e9323550bb"
S = "${UNPACKDIR}/wasm"

inherit localsettings www

do_install() {
    make DESTDIR="${D}" PREFIX="${WWW_ROOT}/gui-v2" install
    install -d ${D}${bindir}
    install -m 755 ${UNPACKDIR}/calc-gui-v2-wasm-sha26.sh ${D}${bindir}
}

RDEPENDS:${PN} += "bash"
