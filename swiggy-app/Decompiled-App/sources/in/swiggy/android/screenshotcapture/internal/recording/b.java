package in.swiggy.android.screenshotcapture.internal.recording;

import android.os.Build;
import in.swiggy.android.screenshotcapture.kit.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63108a;
    public final /* synthetic */ d b;

    public /* synthetic */ b(d dVar, int i2) {
        this.f63108a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f63108a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                dVar.b();
                return Unit.f87273a;
            case 1:
                h hVar = dVar.f63113e;
                if (hVar != null) {
                    hVar.a();
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.screenshotcapture.kit.a aVarA = ((in.swiggy.android.screenshotcapture.internal.b) ((m) dVar.f63110a.get())).f62998a.a();
                return Boolean.valueOf(aVarA.f63315a && (Build.VERSION.SDK_INT >= 26 || aVarA.x));
        }
    }
}
