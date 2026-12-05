package in.swiggy.android.commonsui.exoplayer.datasource;

import com.google.android.exoplayer2.upstream.cache.p;
import com.google.android.exoplayer2.upstream.i;
import com.google.android.exoplayer2.upstream.j;
import com.google.android.exoplayer2.upstream.w;
import in.swiggy.android.commonapp.navigator.e;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f32234a;
    public w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.exoplayer2.ext.okhttp.a f32235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f32236d;

    @Override // com.google.android.exoplayer2.upstream.i
    public final j createDataSource() {
        com.google.android.exoplayer2.ext.okhttp.a aVar = this.f32235c;
        j jVarCreateDataSource = aVar != null ? aVar.createDataSource() : null;
        p pVar = this.f32234a;
        pVar.getClass();
        return new com.google.android.exoplayer2.upstream.cache.b(pVar, jVarCreateDataSource, this.b.createDataSource(), jVarCreateDataSource != null ? new com.google.android.exoplayer2.upstream.cache.a(pVar, 5242880L) : null, com.google.android.exoplayer2.upstream.cache.e.f19522a, 0, this.f32236d);
    }
}
