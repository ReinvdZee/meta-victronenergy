# NOTE: the recipe comes form meta-homeassistant, but they only support OE master.
# https://github.com/meta-homeassistant/meta-homeassistant/commit/99df21ba008269d5802c3c1077972bc6e637742f
#
# Bluetooth support is dropped, not used in Venus. BleRPC is imported lazily so
# bleak / bleak-retry-connector are not needed. zeroconf, habluetooth and
# bluetooth-data-tools are only imported by unused modules.

SUMMARY = "Python library to control Shelly"
HOMEPAGE = "https://github.com/home-assistant-libs/aioshelly"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=dab31a1d28183826937f4b152143a33f"

inherit pypi python_setuptools_build_meta ptest

SRC_URI += " \
    file://0001-pyproject.toml-support-older-setuptools.patch \
    file://0002-rpc_device-import-BleRPC-lazily.patch \
    file://0003-wsrpc-support-older-aiohttp.patch \
"
SRC_URI[sha256sum] = "1b572e63704ff3df93d08e38fccdbb52440b85b3c528d15388506f86f7ab6d80"

RDEPENDS:${PN} = " \
    python3-core \
    python3-aiohttp \
    python3-orjson \
    python3-yarl \
"

