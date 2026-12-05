package androidx.camera.camera2.internal.concurrent;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.res.Resources;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.widget.RemoteViews;
import androidx.appcompat.app.d0;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.r;
import androidx.camera.camera2.internal.j0;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.u;
import androidx.collection.h;
import androidx.compose.ui.platform.u0;
import androidx.core.app.e0;
import androidx.core.app.e1;
import androidx.core.app.g1;
import androidx.core.app.h1;
import androidx.core.app.s0;
import androidx.core.app.t;
import androidx.core.app.t0;
import androidx.core.app.v0;
import androidx.core.b;
import androidx.core.d;
import androidx.core.f;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.exoplayer2.audio.h0;
import com.google.android.exoplayer2.extractor.l;
import com.google.android.exoplayer2.extractor.ts.b0;
import com.google.android.exoplayer2.extractor.ts.c0;
import com.google.android.exoplayer2.extractor.ts.z;
import com.google.android.exoplayer2.extractor.x;
import com.google.android.exoplayer2.util.c;
import com.google.android.exoplayer2.util.w;
import com.google.common.base.i;
import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1040a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1043e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f1044f;

    public a(androidx.core.app.z zVar) {
        ArrayList<e1> arrayList;
        Bundle[] bundleArr;
        int i2;
        ArrayList arrayList2;
        t tVarF;
        int i3;
        this.f1040a = 2;
        new ArrayList();
        this.f1044f = new Bundle();
        this.f1043e = zVar;
        Context context = zVar.f9689a;
        ArrayList arrayList3 = zVar.E;
        ArrayList<e1> arrayList4 = zVar.f9690c;
        ArrayList arrayList5 = zVar.f9691d;
        this.f1041c = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1042d = d0.k(context, zVar.z);
        } else {
            this.f1042d = new Notification.Builder(context);
        }
        Notification notification = zVar.C;
        Resources resources = null;
        ((Notification.Builder) this.f1042d).setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(zVar.f9692e).setContentText(zVar.f9693f).setContentInfo(null).setContentIntent(zVar.f9694g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(zVar.f9696i).setProgress(zVar.n, zVar.o, zVar.p);
        Notification.Builder builder = (Notification.Builder) this.f1042d;
        IconCompat iconCompat = zVar.f9695h;
        builder.setLargeIcon(iconCompat == null ? null : iconCompat.i(context));
        ((Notification.Builder) this.f1042d).setSubText(zVar.f9700m).setUsesChronometer(false).setPriority(zVar.f9697j);
        s0 s0Var = zVar.f9699l;
        if (s0Var instanceof e0) {
            e0 e0Var = (e0) s0Var;
            int i4 = d.ic_call_decline;
            PendingIntent pendingIntent = e0Var.f9603h;
            Integer num = e0Var.f9607l;
            t tVarF2 = pendingIntent == null ? e0Var.f(i4, f.call_notification_hang_up_action, num, b.call_notification_decline_color, e0Var.f9604i) : e0Var.f(i4, f.call_notification_decline_action, num, b.call_notification_decline_color, pendingIntent);
            int i5 = d.ic_call_answer_video;
            int i6 = d.ic_call_answer;
            PendingIntent pendingIntent2 = e0Var.f9602g;
            if (pendingIntent2 == null) {
                tVarF = null;
            } else {
                boolean z = e0Var.f9605j;
                tVarF = e0Var.f(z ? i5 : i6, z ? f.call_notification_answer_video_action : f.call_notification_answer_action, e0Var.f9606k, b.call_notification_answer_color, pendingIntent2);
            }
            ArrayList arrayList6 = new ArrayList(3);
            arrayList6.add(tVarF2);
            ArrayList<t> arrayList7 = e0Var.f9665a.b;
            if (arrayList7 != null) {
                i3 = 2;
                for (t tVar : arrayList7) {
                    tVar.getClass();
                    if (!tVar.f9668a.getBoolean("key_action_priority")) {
                        arrayList6.add(tVar);
                        i3--;
                    }
                    if (tVarF != null && i3 == 1) {
                        arrayList6.add(tVarF);
                        i3--;
                    }
                }
            } else {
                i3 = 2;
            }
            if (tVarF != null && i3 >= 1) {
                arrayList6.add(tVarF);
            }
            Iterator it = arrayList6.iterator();
            while (it.hasNext()) {
                b((t) it.next());
            }
        } else {
            Iterator it2 = zVar.b.iterator();
            while (it2.hasNext()) {
                b((t) it2.next());
            }
        }
        Bundle bundle = zVar.u;
        if (bundle != null) {
            ((Bundle) this.f1044f).putAll(bundle);
        }
        ((Notification.Builder) this.f1042d).setShowWhen(zVar.f9698k);
        ((Notification.Builder) this.f1042d).setLocalOnly(zVar.s);
        ((Notification.Builder) this.f1042d).setGroup(zVar.q);
        ((Notification.Builder) this.f1042d).setSortKey(null);
        ((Notification.Builder) this.f1042d).setGroupSummary(zVar.r);
        this.b = 0;
        ((Notification.Builder) this.f1042d).setCategory(zVar.t);
        ((Notification.Builder) this.f1042d).setColor(zVar.v);
        ((Notification.Builder) this.f1042d).setVisibility(zVar.w);
        ((Notification.Builder) this.f1042d).setPublicVersion(null);
        ((Notification.Builder) this.f1042d).setSound(notification.sound, notification.audioAttributes);
        String str = "";
        if (Build.VERSION.SDK_INT < 28) {
            if (arrayList4 == null) {
                arrayList2 = null;
            } else {
                arrayList2 = new ArrayList(arrayList4.size());
                for (e1 e1Var : arrayList4) {
                    CharSequence charSequence = e1Var.f9609a;
                    String str2 = e1Var.f9610c;
                    if (str2 == null) {
                        str2 = charSequence != null ? "name:" + ((Object) charSequence) : "";
                    }
                    arrayList2.add(str2);
                }
            }
            if (arrayList2 != null) {
                if (arrayList3 == null) {
                    arrayList3 = arrayList2;
                } else {
                    h hVar = new h(arrayList3.size() + arrayList2.size());
                    hVar.addAll(arrayList2);
                    hVar.addAll(arrayList3);
                    arrayList3 = new ArrayList(hVar);
                }
            }
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                ((Notification.Builder) this.f1042d).addPerson((String) it3.next());
            }
        }
        if (arrayList5.size() > 0) {
            Bundle bundle2 = zVar.c().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            int i7 = 0;
            while (i7 < arrayList5.size()) {
                String string = Integer.toString(i7);
                t tVar2 = (t) arrayList5.get(i7);
                Bundle bundle5 = new Bundle();
                if (tVar2.b == null && (i2 = tVar2.f9672f) != 0) {
                    tVar2.b = IconCompat.e(resources, str, i2);
                }
                IconCompat iconCompat2 = tVar2.b;
                Bundle bundle6 = tVar2.f9668a;
                String str3 = str;
                bundle5.putInt("icon", iconCompat2 != null ? iconCompat2.f() : 0);
                bundle5.putCharSequence(EntityTileTextContainer.TITLE, tVar2.f9673g);
                bundle5.putParcelable("actionIntent", tVar2.f9674h);
                Bundle bundle7 = bundle6 != null ? new Bundle(bundle6) : new Bundle();
                bundle7.putBoolean("android.support.allowGeneratedReplies", tVar2.f9670d);
                bundle5.putBundle("extras", bundle7);
                h1[] h1VarArr = tVar2.f9669c;
                if (h1VarArr == null) {
                    bundleArr = null;
                } else {
                    Bundle[] bundleArr2 = new Bundle[h1VarArr.length];
                    int i8 = 0;
                    while (i8 < h1VarArr.length) {
                        h1 h1Var = h1VarArr[i8];
                        h1[] h1VarArr2 = h1VarArr;
                        Bundle bundle8 = new Bundle();
                        h1Var.getClass();
                        int i9 = i8;
                        Bundle[] bundleArr3 = bundleArr2;
                        bundle8.putString("resultKey", "KEY_REPLY");
                        bundle8.putCharSequence(Constants.ScionAnalytics.PARAM_LABEL, null);
                        bundle8.putCharSequenceArray("choices", h1Var.f9622a);
                        bundle8.putBoolean("allowFreeFormInput", true);
                        bundle8.putBundle("extras", h1Var.b);
                        HashSet hashSet = h1Var.f9623c;
                        if (!hashSet.isEmpty()) {
                            ArrayList<String> arrayList8 = new ArrayList<>(hashSet.size());
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                arrayList8.add((String) it4.next());
                            }
                            bundle8.putStringArrayList("allowedDataTypes", arrayList8);
                        }
                        bundleArr3[i9] = bundle8;
                        i8 = i9 + 1;
                        h1VarArr = h1VarArr2;
                        bundleArr2 = bundleArr3;
                    }
                    bundleArr = bundleArr2;
                }
                bundle5.putParcelableArray("remoteInputs", bundleArr);
                bundle5.putBoolean("showsUserInterface", tVar2.f9671e);
                bundle5.putInt("semanticAction", 0);
                bundle4.putBundle(string, bundle5);
                i7++;
                str = str3;
                arrayList4 = arrayList4;
                arrayList5 = arrayList5;
                resources = null;
            }
            arrayList = arrayList4;
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            zVar.c().putBundle("android.car.EXTENSIONS", bundle2);
            ((Bundle) this.f1044f).putBundle("android.car.EXTENSIONS", bundle3);
        } else {
            arrayList = arrayList4;
        }
        ((Notification.Builder) this.f1042d).setExtras(zVar.u);
        ((Notification.Builder) this.f1042d).setRemoteInputHistory(null);
        RemoteViews remoteViews = zVar.x;
        if (remoteViews != null) {
            ((Notification.Builder) this.f1042d).setCustomContentView(remoteViews);
        }
        RemoteViews remoteViews2 = zVar.y;
        if (remoteViews2 != null) {
            ((Notification.Builder) this.f1042d).setCustomBigContentView(remoteViews2);
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            d0.K((Notification.Builder) this.f1042d);
            d0.M((Notification.Builder) this.f1042d);
            d0.N((Notification.Builder) this.f1042d);
            d0.O((Notification.Builder) this.f1042d, zVar.A);
            d0.L((Notification.Builder) this.f1042d, 0);
            if (!TextUtils.isEmpty(zVar.z)) {
                ((Notification.Builder) this.f1042d).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i10 >= 28) {
            for (e1 e1Var2 : arrayList) {
                Notification.Builder builder2 = (Notification.Builder) this.f1042d;
                e1Var2.getClass();
                t0.a(builder2, t0.d(e1Var2));
            }
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            u0.g((Notification.Builder) this.f1042d, zVar.B);
            u0.i((Notification.Builder) this.f1042d);
        }
        if (i11 >= 36) {
            v0.e((Notification.Builder) this.f1042d);
        }
        if (zVar.D) {
            if (((androidx.core.app.z) this.f1043e).r) {
                this.b = 2;
            } else {
                this.b = 1;
            }
            ((Notification.Builder) this.f1042d).setVibrate(null);
            ((Notification.Builder) this.f1042d).setSound(null);
            int i12 = notification.defaults & (-4);
            notification.defaults = i12;
            ((Notification.Builder) this.f1042d).setDefaults(i12);
            if (i11 >= 26) {
                if (TextUtils.isEmpty(((androidx.core.app.z) this.f1043e).q)) {
                    ((Notification.Builder) this.f1042d).setGroup("silent");
                }
                d0.L((Notification.Builder) this.f1042d, this.b);
            }
        }
    }

    public void b(t tVar) {
        int i2;
        if (tVar.b == null && (i2 = tVar.f9672f) != 0) {
            tVar.b = IconCompat.e(null, "", i2);
        }
        IconCompat iconCompat = tVar.b;
        boolean z = tVar.f9670d;
        Bundle bundle = tVar.f9668a;
        Notification.Action.Builder builder = new Notification.Action.Builder(iconCompat != null ? iconCompat.i(null) : null, tVar.f9673g, tVar.f9674h);
        h1[] h1VarArr = tVar.f9669c;
        if (h1VarArr != null) {
            RemoteInput[] remoteInputArr = new RemoteInput[h1VarArr.length];
            for (int i3 = 0; i3 < h1VarArr.length; i3++) {
                h1 h1Var = h1VarArr[i3];
                h1Var.getClass();
                RemoteInput.Builder builderAddExtras = new RemoteInput.Builder("KEY_REPLY").setLabel(null).setChoices(h1Var.f9622a).setAllowFreeFormInput(true).addExtras(h1Var.b);
                if (Build.VERSION.SDK_INT >= 26) {
                    Iterator it = h1Var.f9623c.iterator();
                    while (it.hasNext()) {
                        d0.J(builderAddExtras, (String) it.next());
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    g1.a(builderAddExtras);
                }
                remoteInputArr[i3] = builderAddExtras.build();
            }
            for (RemoteInput remoteInput : remoteInputArr) {
                builder.addRemoteInput(remoteInput);
            }
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", z);
        builder.setAllowGeneratedReplies(z);
        bundle2.putInt("android.support.action.semanticAction", 0);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 28) {
            t0.c(builder);
        }
        if (i4 >= 29) {
            u0.j(builder);
        }
        if (i4 >= 31) {
            androidx.core.app.u0.a(builder);
        }
        bundle2.putBoolean("android.support.action.showsUserInterface", tVar.f9671e);
        builder.addExtras(bundle2);
        ((Notification.Builder) this.f1042d).addAction(builder.build());
    }

    public void c(double d2, float f2) {
        int length = ((float[]) this.f1041c).length + 1;
        int iBinarySearch = Arrays.binarySearch((double[]) this.f1042d, d2);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f1042d = Arrays.copyOf((double[]) this.f1042d, length);
        this.f1041c = Arrays.copyOf((float[]) this.f1041c, length);
        this.f1043e = new double[length];
        double[] dArr = (double[]) this.f1042d;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        ((double[]) this.f1042d)[iBinarySearch] = d2;
        ((float[]) this.f1041c)[iBinarySearch] = f2;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0136  */
    @Override // com.google.android.exoplayer2.extractor.ts.z
    public void d(com.bumptech.glide.util.a aVar) {
        w wVar;
        SparseArray sparseArray;
        w wVar2;
        int i2;
        int i3;
        char c2;
        SparseArray sparseArray2;
        SparseArray sparseArray3 = (SparseArray) this.f1042d;
        SparseIntArray sparseIntArray = (SparseIntArray) this.f1043e;
        x xVar = (x) this.f1041c;
        b0 b0Var = (b0) this.f1044f;
        SparseArray sparseArray4 = b0Var.f17559f;
        SparseBooleanArray sparseBooleanArray = b0Var.f17560g;
        androidx.compose.foundation.lazy.grid.w wVar3 = b0Var.f17558e;
        List list = b0Var.b;
        int i4 = b0Var.f17555a;
        if (aVar.q() != 2) {
            return;
        }
        if (i4 == 1 || i4 == 2 || b0Var.f17565l == 1) {
            wVar = (w) list.get(0);
        } else {
            wVar = new w(((w) list.get(0)).c());
            list.add(wVar);
        }
        if ((aVar.q() & 128) == 0) {
            return;
        }
        aVar.B(1);
        int iV = aVar.v();
        aVar.B(3);
        aVar.c(0, xVar.f17811d, 2);
        xVar.o(0);
        xVar.r(3);
        b0Var.r = xVar.i(13);
        aVar.c(0, xVar.f17811d, 2);
        xVar.o(0);
        xVar.r(4);
        aVar.B(xVar.i(12));
        if (i4 == 2 && b0Var.p == null) {
            com.google.android.exoplayer2.extractor.ts.e0 e0VarA = wVar3.a(21, new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(21, (String) null, (ArrayList) null, com.google.android.exoplayer2.util.x.f19763f));
            b0Var.p = e0VarA;
            if (e0VarA != null) {
                e0VarA.a(wVar, b0Var.f17564k, new com.google.android.exoplayer2.extractor.ts.d0(iV, 21, 8192));
            }
        }
        sparseArray3.clear();
        sparseIntArray.clear();
        int iA = aVar.a();
        while (iA > 0) {
            aVar.c(0, xVar.f17811d, 5);
            xVar.o(0);
            int i5 = xVar.i(8);
            xVar.r(3);
            int i6 = xVar.i(13);
            xVar.r(4);
            int i7 = xVar.i(12);
            int i8 = aVar.b;
            int i9 = i8 + i7;
            int i10 = iA;
            SparseArray sparseArray5 = sparseArray4;
            w wVar4 = wVar;
            int i11 = -1;
            ArrayList arrayList = null;
            x xVar2 = xVar;
            String strTrim = null;
            while (true) {
                if (aVar.b >= i9) {
                    i3 = iV;
                    break;
                }
                int iQ = aVar.q();
                i3 = iV;
                int iQ2 = aVar.b + aVar.q();
                if (iQ2 > i9) {
                    break;
                }
                SparseArray sparseArray6 = sparseArray3;
                if (iQ == 5) {
                    long jR = aVar.r();
                    if (jR == 1094921523) {
                        i11 = 129;
                    } else if (jR == 1161904947) {
                        i11 = 135;
                    } else if (jR == 1094921524) {
                        i11 = 172;
                    } else if (jR == 1212503619) {
                        i11 = 36;
                    }
                } else if (iQ == 106) {
                    i11 = 129;
                } else if (iQ == 122) {
                    i11 = 135;
                } else if (iQ == 127) {
                    if (aVar.q() == 21) {
                        i11 = 172;
                    }
                } else if (iQ == 123) {
                    i11 = 138;
                } else if (iQ == 10) {
                    iQ2 = iQ2;
                    strTrim = aVar.o(3, i.f22913c).trim();
                } else if (iQ == 89) {
                    arrayList = new ArrayList();
                    while (aVar.b < iQ2) {
                        String strTrim2 = aVar.o(3, i.f22913c).trim();
                        aVar.q();
                        byte[] bArr = new byte[4];
                        aVar.c(0, bArr, 4);
                        arrayList.add(new c0(strTrim2, bArr));
                        iQ2 = iQ2;
                    }
                    iQ2 = iQ2;
                    i11 = 89;
                } else {
                    iQ2 = iQ2;
                    if (iQ == 111) {
                        i11 = 257;
                    }
                }
                aVar.B(iQ2 - aVar.b);
                iV = i3;
                sparseArray3 = sparseArray6;
            }
            SparseArray sparseArray7 = sparseArray3;
            aVar.A(i9);
            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(i11, strTrim, arrayList, Arrays.copyOfRange(aVar.f15602a, i8, i9));
            if (i5 == 6 || i5 == 5) {
                i5 = i11;
            }
            iA = i10 - (i7 + 5);
            int i12 = i4 == 2 ? i5 : i6;
            if (sparseBooleanArray.get(i12)) {
                sparseArray2 = sparseArray7;
                c2 = 21;
            } else {
                c2 = 21;
                com.google.android.exoplayer2.extractor.ts.e0 e0VarA2 = (i4 == 2 && i5 == 21) ? b0Var.p : wVar3.a(i5, aVar2);
                if (i4 != 2 || i6 < sparseIntArray.get(i12, 8192)) {
                    sparseIntArray.put(i12, i6);
                    sparseArray2 = sparseArray7;
                    sparseArray2.put(i12, e0VarA2);
                } else {
                    sparseArray2 = sparseArray7;
                }
            }
            sparseArray3 = sparseArray2;
            xVar = xVar2;
            sparseArray4 = sparseArray5;
            wVar = wVar4;
            iV = i3;
        }
        SparseArray sparseArray8 = sparseArray4;
        int i13 = iV;
        w wVar5 = wVar;
        SparseArray sparseArray9 = sparseArray3;
        int size = sparseIntArray.size();
        int i14 = 0;
        while (i14 < size) {
            int iKeyAt = sparseIntArray.keyAt(i14);
            int iValueAt = sparseIntArray.valueAt(i14);
            sparseBooleanArray.put(iKeyAt, true);
            b0Var.f17561h.put(iValueAt, true);
            com.google.android.exoplayer2.extractor.ts.e0 e0Var = (com.google.android.exoplayer2.extractor.ts.e0) sparseArray9.valueAt(i14);
            if (e0Var != null) {
                if (e0Var != b0Var.p) {
                    i2 = i13;
                    wVar2 = wVar5;
                    e0Var.a(wVar2, b0Var.f17564k, new com.google.android.exoplayer2.extractor.ts.d0(i2, iKeyAt, 8192));
                } else {
                    wVar2 = wVar5;
                    i2 = i13;
                }
                sparseArray = sparseArray8;
                sparseArray.put(iValueAt, e0Var);
            } else {
                sparseArray = sparseArray8;
                wVar2 = wVar5;
                i2 = i13;
            }
            i14++;
            sparseArray8 = sparseArray;
            i13 = i2;
            wVar5 = wVar2;
        }
        SparseArray sparseArray10 = sparseArray8;
        if (i4 == 2) {
            if (b0Var.f17566m) {
                return;
            }
            b0Var.f17564k.x();
            b0Var.f17565l = 0;
            b0Var.f17566m = true;
            return;
        }
        sparseArray10.remove(this.b);
        int i15 = i4 == 1 ? 0 : b0Var.f17565l - 1;
        b0Var.f17565l = i15;
        if (i15 == 0) {
            b0Var.f17564k.x();
            b0Var.f17566m = true;
        }
    }

    public int e(String str) {
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.b, str);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        c.g();
        return iGlGetAttribLocation;
    }

    public String f(String str) {
        HashMap map = (HashMap) this.f1043e;
        if (!map.containsKey(str)) {
            return null;
        }
        for (String str2 : (List) map.get(str)) {
            Iterator it = ((ArrayList) this.f1042d).iterator();
            while (it.hasNext()) {
                u implementation = ((u) it.next()).getImplementation();
                in.swiggy.android.feature.logout.a.j(implementation instanceof j0, "CameraInfo doesn't contain Camera2 implementation.");
                if (str2.equals(((j0) ((j0) implementation).f1114c.f57568a).f1113a)) {
                    return str2;
                }
            }
        }
        return null;
    }

    public String toString() {
        switch (this.f1040a) {
            case 1:
                return "pos =" + Arrays.toString((double[]) this.f1042d) + " period=" + Arrays.toString((float[]) this.f1041c);
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.z
    public void a(w wVar, l lVar, com.google.android.exoplayer2.extractor.ts.d0 d0Var) {
    }

    public a(r rVar) {
        this.f1040a = 0;
        this.b = 0;
        HashMap map = new HashMap();
        this.f1043e = map;
        this.f1044f = new HashSet();
        this.f1041c = new ArrayList();
        this.f1042d = new ArrayList();
        Set hashSet = new HashSet();
        try {
            hashSet = rVar.f1030a.m();
        } catch (CameraAccessExceptionCompat unused) {
            in.swiggy.android.instamart_widgets.di.b.u("Camera2CameraCoordinator", "Failed to get concurrent camera ids");
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ArrayList arrayList = new ArrayList((Set) it.next());
            if (arrayList.size() >= 2) {
                String str = (String) arrayList.get(0);
                String str2 = (String) arrayList.get(1);
                try {
                    if (s.F(rVar, str) && s.F(rVar, str2)) {
                        ((HashSet) this.f1044f).add(new HashSet(Arrays.asList(str, str2)));
                        if (!map.containsKey(str)) {
                            map.put(str, new ArrayList());
                        }
                        if (!map.containsKey(str2)) {
                            map.put(str2, new ArrayList());
                        }
                        ((List) map.get(str)).add((String) arrayList.get(1));
                        ((List) map.get(str2)).add((String) arrayList.get(0));
                    }
                } catch (InitializationException unused2) {
                    in.swiggy.android.instamart_widgets.di.b.s("Camera2CameraCoordinator", androidx.camera.camera2.internal.l.q("Concurrent camera id pair: (", str, ", ", str2, ") is not backward compatible"));
                }
            }
        }
    }

    public /* synthetic */ a() {
        this.f1040a = 1;
    }

    public a(String str, String str2) {
        this.f1040a = 5;
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.b = iGlCreateProgram;
        c.g();
        c.a(iGlCreateProgram, 35633, str);
        c.a(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 1) {
            String strValueOf = String.valueOf(GLES20.glGetProgramInfoLog(iGlCreateProgram));
            LogInstrumentation.e("GlUtil", strValueOf.length() != 0 ? "Unable to link shader program: \n".concat(strValueOf) : new String("Unable to link shader program: \n"));
        }
        GLES20.glUseProgram(iGlCreateProgram);
        this.f1043e = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.f1041c = new in.swiggy.android.discovery.sheets.a[iArr2[0]];
        for (int i2 = 0; i2 < iArr2[0]; i2++) {
            int i3 = this.b;
            int[] iArr3 = new int[1];
            GLES20.glGetProgramiv(i3, 35722, iArr3, 0);
            int i4 = iArr3[0];
            byte[] bArr = new byte[i4];
            GLES20.glGetActiveAttrib(i3, i2, i4, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            for (int i5 = 0; i5 < i4; i5++) {
                if (bArr[i5] == 0) {
                    i4 = i5;
                    break;
                }
            }
            String str3 = new String(bArr, 0, i4);
            GLES20.glGetAttribLocation(i3, str3);
            in.swiggy.android.discovery.sheets.a aVar = new in.swiggy.android.discovery.sheets.a(28);
            ((in.swiggy.android.discovery.sheets.a[]) this.f1041c)[i2] = aVar;
            ((HashMap) this.f1043e).put(str3, aVar);
        }
        this.f1044f = new HashMap();
        int[] iArr4 = new int[1];
        GLES20.glGetProgramiv(this.b, 35718, iArr4, 0);
        this.f1042d = new com.moengage.core.internal.utils.a[iArr4[0]];
        for (int i6 = 0; i6 < iArr4[0]; i6++) {
            int i7 = this.b;
            int[] iArr5 = new int[1];
            GLES20.glGetProgramiv(i7, 35719, iArr5, 0);
            int i8 = iArr5[0];
            byte[] bArr2 = new byte[i8];
            GLES20.glGetActiveUniform(i7, i6, i8, new int[1], 0, new int[1], 0, new int[1], 0, bArr2, 0);
            for (int i9 = 0; i9 < i8; i9++) {
                if (bArr2[i9] == 0) {
                    i8 = i9;
                    break;
                }
            }
            String str4 = new String(bArr2, 0, i8);
            GLES20.glGetUniformLocation(i7, str4);
            com.moengage.core.internal.utils.a aVar2 = new com.moengage.core.internal.utils.a(29);
            ((com.moengage.core.internal.utils.a[]) this.f1042d)[i6] = aVar2;
            ((HashMap) this.f1044f).put(str4, aVar2);
        }
        c.g();
    }

    public a(h0 h0Var, com.airbnb.lottie.network.d dVar, byte[] bArr, androidx.camera.camera2.internal.compat.workaround.f[] fVarArr, int i2) {
        this.f1040a = 3;
        this.f1041c = h0Var;
        this.f1042d = dVar;
        this.f1043e = bArr;
        this.f1044f = fVarArr;
        this.b = i2;
    }

    public a(b0 b0Var, int i2) {
        this.f1040a = 4;
        this.f1044f = b0Var;
        this.f1041c = new x(new byte[5], 5);
        this.f1042d = new SparseArray();
        this.f1043e = new SparseIntArray();
        this.b = i2;
    }
}
