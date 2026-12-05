package in.swiggy.android.searchlanding;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class r implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63714a;
    public final /* synthetic */ u b;

    public /* synthetic */ r(u uVar, int i2) {
        this.f63714a = i2;
        this.b = uVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f63714a;
        u uVar = this.b;
        switch (i2) {
            case 0:
                return uVar.f63762h;
            case 1:
                String value = uVar.f().getValue("srp_store_config_update");
                boolean z = false;
                if (value != null && com.facebook.appevents.j.O(value, com.facebook.appevents.j.O("true", false))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                return uVar.f63762h;
            default:
                return uVar.f63762h;
        }
    }
}
