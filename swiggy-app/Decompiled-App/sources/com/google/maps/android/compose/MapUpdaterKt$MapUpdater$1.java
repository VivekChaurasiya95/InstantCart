package com.google.maps.android.compose;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 176)
public final class MapUpdaterKt$MapUpdater$1 extends Lambda implements Function0<s> {
    public final /* synthetic */ com.google.android.gms.maps.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f23340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f23341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.unit.d f23342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LayoutDirection f23343f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapUpdaterKt$MapUpdater$1(com.google.android.gms.maps.g gVar, c cVar, n nVar, androidx.compose.ui.unit.d dVar, LayoutDirection layoutDirection) {
        super(0);
        this.b = gVar;
        this.f23340c = cVar;
        this.f23341d = nVar;
        this.f23342e = dVar;
        this.f23343f = layoutDirection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new s(this.b, this.f23340c, this.f23341d, this.f23342e, this.f23343f);
    }
}
