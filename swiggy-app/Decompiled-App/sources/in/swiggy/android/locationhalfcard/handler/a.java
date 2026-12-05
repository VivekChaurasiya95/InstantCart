package in.swiggy.android.locationhalfcard.handler;

import com.facebook.appevents.codeless.i;
import com.facebook.appevents.j;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.discovery.category.p;
import in.swiggy.android.mndutils.navigation.b0;
import in.swiggy.android.mndutils.navigation.h0;
import in.swiggy.android.mndutils.navigation.k0;
import in.swiggy.android.repositories.saveablecontexts.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55501a;
    public final /* synthetic */ c b;

    public /* synthetic */ a(c cVar, int i2) {
        this.f55501a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String name;
        int i2 = this.f55501a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(j.O(((h) cVar.f55510h).b("enable_gps_off_two_step_flow", "null"), false));
            case 1:
                cVar.s = false;
                cVar.f55512j.setValue(new l(new b0(cVar.f55513k)));
                return Unit.f87273a;
            case 2:
                String value = cVar.f55515m.getValue("android_home_revamp_ftue_config");
                return value == null ? "{    \"is_enabled\": \"true\",    \"frequency_count\": \"1\",    \"greeting_text\": \"Hi there \\uD83D\\uDC4B\",    \"ftue_text\": \"You can now find all\\nyour categories on top\\nof the page\",    \"cta_text\": \"Alright, got it\"  }" : value;
            case 3:
                try {
                    return (p) in.swiggy.android.tejas.commons.utils.a.a().a((String) cVar.y.getF87262a(), p.class);
                } catch (Exception e2) {
                    if (c.class.isAnonymousClass()) {
                        name = c.class.getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    } else {
                        name = c.class.getSimpleName();
                        if (name.length() > 23) {
                            name = name.substring(0, 23);
                        }
                    }
                    w.l(name, e2);
                    return new p(0);
                }
            case 4:
                cVar.t = false;
                cVar.f55512j.setValue(new l(k0.f57310a));
                return Unit.f87273a;
            default:
                cVar.s = false;
                i.f15996a = true;
                cVar.f55512j.setValue(new l(h0.f57288a));
                return Unit.f87273a;
        }
    }
}
