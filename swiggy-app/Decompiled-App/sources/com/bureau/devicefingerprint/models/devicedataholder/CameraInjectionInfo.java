package com.bureau.devicefingerprint.models.devicedataholder;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/CameraInjectionInfo;", "", "isInjectionPossible", "", "packageNamesOfInjectionApps", "", "", "(ZLjava/util/List;)V", "()Z", "getPackageNamesOfInjectionApps", "()Ljava/util/List;", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CameraInjectionInfo {
    private final boolean isInjectionPossible;

    @NotNull
    private final List<String> packageNamesOfInjectionApps;

    public CameraInjectionInfo(boolean z, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? EmptyList.f87280a : list);
    }

    @NotNull
    public final List<String> getPackageNamesOfInjectionApps() {
        return this.packageNamesOfInjectionApps;
    }

    /* JADX INFO: renamed from: isInjectionPossible, reason: from getter */
    public final boolean getIsInjectionPossible() {
        return this.isInjectionPossible;
    }

    public CameraInjectionInfo(boolean z, @NotNull List<String> list) {
        list.getClass();
        this.isInjectionPossible = z;
        this.packageNamesOfInjectionApps = list;
    }

    public CameraInjectionInfo() {
        this(false, null, 3, null);
    }
}
