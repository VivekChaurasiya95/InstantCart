package com.moengage.core.internal.data.reports;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24035a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ j(m mVar, ArrayList arrayList) {
        this.f24035a = 0;
        this.b = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24035a;
        ArrayList arrayList = this.b;
        switch (i2) {
            case 0:
                return "Core_ReportsHandler addRetryReason() : retryReason: " + arrayList;
            case 1:
                return arrayList;
            case 2:
                return Integer.valueOf(arrayList.size());
            case 3:
                return Integer.valueOf(arrayList.size());
            case 4:
                return Integer.valueOf(arrayList.size());
            default:
                if (arrayList.isEmpty()) {
                    return EmptyList.f87280a;
                }
                return arrayList.subList((((CharSequence) CollectionsKt.U(arrayList)).length() != 0 || arrayList.size() <= 1) ? 0 : 1, ((CharSequence) CollectionsKt.c0(arrayList)).length() == 0 ? arrayList.size() - 1 : arrayList.size());
        }
    }

    public /* synthetic */ j(int i2, ArrayList arrayList) {
        this.f24035a = i2;
        this.b = arrayList;
    }
}
