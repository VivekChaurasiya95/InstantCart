package com.bureau.devicefingerprint.models.devicedataholder;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B%\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/Hdi;", "", "kst", "", "", "sc", "(Ljava/util/List;Ljava/util/List;)V", "getKst", "()Ljava/util/List;", "setKst", "(Ljava/util/List;)V", "getSc", "setSc", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Hdi {

    @NotNull
    private List<String> kst;

    @NotNull
    private List<String> sc;

    public Hdi(List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? EmptyList.f87280a : list2);
    }

    @NotNull
    public final List<String> getKst() {
        return this.kst;
    }

    @NotNull
    public final List<String> getSc() {
        return this.sc;
    }

    public final void setKst(@NotNull List<String> list) {
        list.getClass();
        this.kst = list;
    }

    public final void setSc(@NotNull List<String> list) {
        list.getClass();
        this.sc = list;
    }

    public Hdi(@NotNull List<String> list, @NotNull List<String> list2) {
        list.getClass();
        list2.getClass();
        this.kst = list;
        this.sc = list2;
    }

    public Hdi() {
        this(null, null, 3, null);
    }
}
