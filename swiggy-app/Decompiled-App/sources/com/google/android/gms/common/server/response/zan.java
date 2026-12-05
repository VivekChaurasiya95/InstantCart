package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zan> CREATOR = new com.google.android.gms.common.moduleinstall.a(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20876a;
    public final HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20877c;

    public zan(int i2, String str, ArrayList arrayList) {
        this.f20876a = i2;
        HashMap map = new HashMap();
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            zal zalVar = (zal) arrayList.get(i3);
            String str2 = zalVar.b;
            ArrayList arrayList2 = zalVar.f20873c;
            HashMap map2 = new HashMap();
            c0.i(arrayList2);
            int size2 = arrayList2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                zam zamVar = (zam) arrayList2.get(i4);
                map2.put(zamVar.b, zamVar.f20875c);
            }
            map.put(str2, map2);
        }
        this.b = map;
        c0.i(str);
        this.f20877c = str;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            Map map3 = (Map) map.get((String) it.next());
            Iterator it2 = map3.keySet().iterator();
            while (it2.hasNext()) {
                ((FastJsonResponse$Field) map3.get((String) it2.next())).f20864j = this;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        HashMap map = this.b;
        for (String str : map.keySet()) {
            sb.append(str);
            sb.append(":\n");
            Map map2 = (Map) map.get(str);
            for (String str2 : map2.keySet()) {
                a1.B(sb, "  ", str2, ComposeSessionReplayConstants.Formats.COLON_SPACE);
                sb.append(map2.get(str2));
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20876a);
        ArrayList arrayList = new ArrayList();
        HashMap map = this.b;
        for (String str : map.keySet()) {
            arrayList.add(new zal(str, (Map) map.get(str)));
        }
        x.c1(parcel, 2, arrayList, false);
        x.Y0(parcel, 3, this.f20877c, false);
        x.f1(iE1, parcel);
    }
}
