package in.juspay.hypersdk.core;

import in.juspay.hyperupi.commonLibrary.v18.CL18;
import org.npci.upi.security.services.CLRemoteResultReceiver;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27649a = 0;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f27651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f27652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f27653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f27654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f27655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f27656i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f27657j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f27658k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f27659l;

    public /* synthetic */ r0(SdkTracker sdkTracker, String str, String str2, String str3, Integer num, String str4, Long l2, Long l3, Object obj, Object obj2, String str5) {
        this.f27654g = sdkTracker;
        this.b = str;
        this.f27650c = str2;
        this.f27651d = str3;
        this.f27655h = num;
        this.f27652e = str4;
        this.f27656i = l2;
        this.f27657j = l3;
        this.f27658k = obj;
        this.f27659l = obj2;
        this.f27653f = str5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27649a;
        Object obj = this.f27657j;
        Object obj2 = this.f27656i;
        Object obj3 = this.f27655h;
        Object obj4 = this.f27654g;
        switch (i2) {
            case 0:
                ((SdkTracker) obj4).lambda$trackApiCalls$9(this.b, this.f27650c, this.f27651d, (Integer) obj3, this.f27652e, (Long) obj2, (Long) obj, this.f27658k, this.f27659l, this.f27653f);
                break;
            default:
                String str = (String) this.f27658k;
                CLRemoteResultReceiver cLRemoteResultReceiver = (CLRemoteResultReceiver) this.f27659l;
                CL18.getCredentials$lambda$12((CL18) obj4, this.b, this.f27650c, this.f27651d, this.f27652e, this.f27653f, (String) obj3, (String) obj2, (String) obj, str, cLRemoteResultReceiver);
                break;
        }
    }

    public /* synthetic */ r0(CL18 cl18, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, CLRemoteResultReceiver cLRemoteResultReceiver) {
        this.f27654g = cl18;
        this.b = str;
        this.f27650c = str2;
        this.f27651d = str3;
        this.f27652e = str4;
        this.f27653f = str5;
        this.f27655h = str6;
        this.f27656i = str7;
        this.f27657j = str8;
        this.f27658k = str9;
        this.f27659l = cLRemoteResultReceiver;
    }
}
