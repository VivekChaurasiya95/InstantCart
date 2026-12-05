package com.bureau.backendconfig.models;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final int BACKEND_CONFIG_API_MAX_RETRY_COUNT = 0;
    public static final int BACKEND_CONFIG_API_TIMEOUT_MS = 5000;

    public static final boolean isValid(@NotNull BackendConfigDto backendConfigDto) {
        backendConfigDto.getClass();
        return (backendConfigDto.getConfigExpirySeconds() == null || backendConfigDto.getFeatureFlags() == null) ? false : true;
    }
}
