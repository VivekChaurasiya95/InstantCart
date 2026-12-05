package androidx.activity.result;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class f extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f205a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.activity.result.contract.a f207d;

    public /* synthetic */ f(g gVar, String str, androidx.activity.result.contract.a aVar, int i2) {
        this.f205a = i2;
        this.b = gVar;
        this.f206c = str;
        this.f207d = aVar;
    }

    @Override // androidx.activity.result.b
    public final void a(Object obj) throws Exception {
        int i2 = this.f205a;
        androidx.activity.result.contract.a aVar = this.f207d;
        String str = this.f206c;
        g gVar = this.b;
        switch (i2) {
            case 0:
                LinkedHashMap linkedHashMap = gVar.b;
                ArrayList arrayList = gVar.f210d;
                Object obj2 = linkedHashMap.get(str);
                if (obj2 == null) {
                    com.google.gson.internal.c.n("Attempting to launch an unregistered ActivityResultLauncher with contract ", aVar, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue = ((Number) obj2).intValue();
                arrayList.add(str);
                try {
                    gVar.b(iIntValue, aVar, obj);
                    return;
                } catch (Exception e2) {
                    arrayList.remove(str);
                    throw e2;
                }
            default:
                ArrayList arrayList2 = gVar.f210d;
                Object obj3 = gVar.b.get(str);
                if (obj3 == null) {
                    com.google.gson.internal.c.n("Attempting to launch an unregistered ActivityResultLauncher with contract ", aVar, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue2 = ((Number) obj3).intValue();
                arrayList2.add(str);
                try {
                    gVar.b(iIntValue2, aVar, obj);
                    return;
                } catch (Exception e3) {
                    arrayList2.remove(str);
                    throw e3;
                }
        }
    }

    @Override // androidx.activity.result.b
    public final void b() {
        int i2 = this.f205a;
        String str = this.f206c;
        g gVar = this.b;
        switch (i2) {
            case 0:
                gVar.f(str);
                break;
            default:
                gVar.f(str);
                break;
        }
    }
}
