package com.bureau.devicefingerprint.models;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/bureau/devicefingerprint/models/Packages;", "", "packageList", "", "", "(Ljava/util/List;)V", "getPackageList", "()Ljava/util/List;", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Packages {

    @NotNull
    private final List<String> packageList;

    public Packages(@NotNull List<String> list) {
        list.getClass();
        this.packageList = list;
    }

    @NotNull
    public final List<String> getPackageList() {
        return this.packageList;
    }
}
