package in.swiggy.android.instamartcommons.imReels.player;

import androidx.camera.camera2.internal.m;
import com.google.android.exoplayer2.q1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55189a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f55190c;

    public /* synthetic */ a(d dVar, int i2, int i3) {
        this.f55189a = i3;
        this.b = dVar;
        this.f55190c = i2;
    }

    @Override // com.google.android.exoplayer2.q1
    public final void b(int i2, Object obj) {
        int i3 = this.f55189a;
        int i4 = this.f55190c;
        d dVar = this.b;
        switch (i3) {
            case 0:
                dVar.f55200f.post(new m(dVar, i4, 7));
                break;
            default:
                in.swiggy.android.instamartcommons.imReels.fragment.d dVar2 = dVar.f55204j;
                if (dVar2 != null) {
                    dVar2.invoke(Integer.valueOf(i4));
                }
                break;
        }
    }
}
