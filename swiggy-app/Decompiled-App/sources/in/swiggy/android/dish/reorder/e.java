package in.swiggy.android.dish.reorder;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43803a;
    public final /* synthetic */ f b;

    public /* synthetic */ e(f fVar, int i2) {
        this.f43803a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        String str;
        int i2 = this.f43803a;
        boolean z = false;
        f fVar = this.b;
        switch (i2) {
            case 0:
                String str2 = fVar.f43692j.mImagePath;
                if ((str2 != null && str2.length() != 0) || ((str = fVar.f43692j.mDescription) != null && str.length() != 0)) {
                    fVar.k3.invoke();
                }
                return Unit.f87273a;
            case 1:
                if (fVar.r && fVar.s.length() == 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                if (fVar.r && fVar.s.length() == 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
