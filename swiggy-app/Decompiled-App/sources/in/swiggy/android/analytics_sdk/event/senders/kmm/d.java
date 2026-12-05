package in.swiggy.android.analytics_sdk.event.senders.kmm;

import in.swiggy.klytics.model.common.f;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30158a;
    public final /* synthetic */ in.swiggy.matchhours_kit.utils.a b;

    public /* synthetic */ d(in.swiggy.matchhours_kit.utils.a aVar, int i2) {
        this.f30158a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f30158a;
        in.swiggy.matchhours_kit.utils.a aVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.klytics.eventObjects.iplevents.a aVar2 = (in.swiggy.klytics.eventObjects.iplevents.a) obj;
                aVar2.getClass();
                String strValueOf = String.valueOf(aVar.f85365e);
                String strValueOf2 = String.valueOf(aVar.f85363c);
                String strValueOf3 = String.valueOf(aVar.f85364d);
                String strValueOf4 = String.valueOf(aVar.f85366f);
                String str = aVar.f85367g;
                String str2 = str == null ? "" : str;
                String str3 = aVar.f85368h;
                return aVar2.f84595a.e(new f("click", String.valueOf(aVar.f85362a), "click-ipl-floaty-widget", String.valueOf(aVar.b), 9999L, in.swiggy.klytics.eventObjects.iplevents.a.a(strValueOf, strValueOf2, strValueOf3, strValueOf4, str2, str3 == null ? "-" : str3), new in.swiggy.klytics.model.input.e()));
            case 1:
                in.swiggy.klytics.eventObjects.iplevents.a aVar3 = (in.swiggy.klytics.eventObjects.iplevents.a) obj;
                aVar3.getClass();
                String strValueOf5 = String.valueOf(aVar.f85365e);
                String strValueOf6 = String.valueOf(aVar.f85363c);
                String strValueOf7 = String.valueOf(aVar.f85364d);
                String strValueOf8 = String.valueOf(aVar.f85366f);
                String str4 = aVar.f85367g;
                String str5 = str4 == null ? "" : str4;
                String str6 = aVar.f85368h;
                return aVar3.f84595a.e(new f("click", String.valueOf(aVar.f85362a), "click-dismiss-ipl-floaty-widget", String.valueOf(aVar.b), 9999L, in.swiggy.klytics.eventObjects.iplevents.a.a(strValueOf5, strValueOf6, strValueOf7, strValueOf8, str5, str6 == null ? "-" : str6), new in.swiggy.klytics.model.input.e()));
            default:
                in.swiggy.klytics.eventObjects.iplevents.a aVar4 = (in.swiggy.klytics.eventObjects.iplevents.a) obj;
                aVar4.getClass();
                String strValueOf9 = String.valueOf(aVar.f85365e);
                String strValueOf10 = String.valueOf(aVar.f85363c);
                String strValueOf11 = String.valueOf(aVar.f85364d);
                String strValueOf12 = String.valueOf(aVar.f85366f);
                String str7 = aVar.f85367g;
                String str8 = str7 == null ? "" : str7;
                String str9 = aVar.f85368h;
                return aVar4.f84595a.e(new f("impression", String.valueOf(aVar.f85362a), "impression-ipl-floaty-widget", String.valueOf(aVar.b), 9999L, in.swiggy.klytics.eventObjects.iplevents.a.a(strValueOf9, strValueOf10, strValueOf11, strValueOf12, str8, str9 == null ? "-" : str9), new in.swiggy.klytics.model.input.e()));
        }
    }
}
