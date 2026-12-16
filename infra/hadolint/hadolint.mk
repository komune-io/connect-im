# The hadolint image pinned in the Dockerfile next to this file, which Dependabot bumps.
override HADOLINT_DOCKERFILE := $(shell git rev-parse --show-toplevel)/infra/hadolint/Dockerfile
override HADOLINT_IMAGE := $(shell sed -n 's/^FROM \([^ ]*\) AS hadolint$$/\1/p' '$(HADOLINT_DOCKERFILE)')
ifeq ($(HADOLINT_IMAGE),)
$(error No `FROM <image> AS hadolint` in '$(HADOLINT_DOCKERFILE)')
endif
