package in.swiggy.android.commonsui.viewpager;

import com.facebook.appevents.j;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33027a;
    public final /* synthetic */ InstaDotPageIndicator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f33028c;

    public /* synthetic */ e(InstaDotPageIndicator instaDotPageIndicator, int i2, int i3) {
        this.f33027a = i3;
        this.b = instaDotPageIndicator;
        this.f33028c = i2;
    }

    public final void a() {
        int i2 = this.f33027a;
        int i3 = this.f33028c;
        InstaDotPageIndicator instaDotPageIndicator = this.b;
        switch (i2) {
            case 0:
                ArrayList arrayList = instaDotPageIndicator.f33009m;
                c cVar = (c) j.K(arrayList.size() - 1, arrayList);
                if (cVar != null) {
                    cVar.f33015a = IndicatorDot$State.SMALL;
                }
                ArrayList arrayList2 = instaDotPageIndicator.f33009m;
                c cVar2 = (c) j.K(arrayList2.size() - 2, arrayList2);
                if (cVar2 != null) {
                    cVar2.f33015a = IndicatorDot$State.MEDIUM;
                }
                c cVar3 = new c();
                cVar3.f33015a = IndicatorDot$State.ACTIVE;
                instaDotPageIndicator.f33009m.add(i3, cVar3);
                instaDotPageIndicator.invalidate();
                break;
            default:
                c cVar4 = (c) j.K(0, instaDotPageIndicator.f33009m);
                if (cVar4 != null) {
                    cVar4.f33015a = IndicatorDot$State.SMALL;
                }
                c cVar5 = (c) j.K(1, instaDotPageIndicator.f33009m);
                if (cVar5 != null) {
                    cVar5.f33015a = IndicatorDot$State.MEDIUM;
                }
                c cVar6 = new c();
                cVar6.f33015a = IndicatorDot$State.ACTIVE;
                instaDotPageIndicator.f33009m.add(i3, cVar6);
                instaDotPageIndicator.invalidate();
                break;
        }
    }
}
