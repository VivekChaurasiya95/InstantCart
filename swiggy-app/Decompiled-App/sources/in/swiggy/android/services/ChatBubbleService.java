package in.swiggy.android.services;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.feature.chatbubble.FloatingBubbleService;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/services/ChatBubbleService;", "Lin/swiggy/android/feature/chatbubble/FloatingBubbleService;", "<init>", "()V", "com/facebook/appevents/cloudbridge/c", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ChatBubbleService extends FloatingBubbleService {
    public static in.swiggy.android.tejas.apiServices.f y;
    public static SharedPreferences z;
    public int q;
    public int r;
    public String s;
    public String t;
    public String u;
    public String v;
    public l w;
    public in.swiggy.android.analytics.interfaces.a x;

    public ChatBubbleService() {
        this.f47842e = new Point();
        this.t = "";
        this.u = "support";
        this.v = "";
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c3  */
    @Override // in.swiggy.android.feature.chatbubble.FloatingBubbleService, dagger.android.DaggerService, android.app.Service
    public final void onCreate() {
        String strValueOf;
        super.onCreate();
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        w1 w1Var = (w1) ((SwiggyApplication) ((CommonAppApplication) applicationContext)).u();
        dagger.android.support.a.e0(this, (l) w1Var.e1.get());
        dagger.android.support.a.l(this, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
        List listA = in.swiggy.android.feature.chatbubble.a.a();
        int size = listA.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            List conversations = ((in.swiggy.android.tejas.feature.chathead.models.a) listA.get(i3)).getConversations();
            if (conversations == null) {
                conversations = EmptyList.f87280a;
            }
            int size2 = conversations.size();
            for (int i4 = 0; i4 < size2; i4++) {
                Boolean read = ((in.swiggy.android.tejas.feature.chathead.models.c) conversations.get(i4)).getRead();
                if (read != null && !read.booleanValue()) {
                    i2++;
                }
            }
        }
        this.q = i2;
        List listA2 = in.swiggy.android.feature.chatbubble.a.a();
        int size3 = listA2.size();
        int size4 = 0;
        for (int i5 = 0; i5 < size3; i5++) {
            List conversations2 = ((in.swiggy.android.tejas.feature.chathead.models.a) listA2.get(i5)).getConversations();
            if (conversations2 == null) {
                conversations2 = EmptyList.f87280a;
            }
            size4 += conversations2.size();
        }
        this.r = size4;
        List listA3 = in.swiggy.android.feature.chatbubble.a.a();
        String strValueOf2 = "";
        if (listA3.isEmpty()) {
            strValueOf = "";
        } else {
            List conversations3 = ((in.swiggy.android.tejas.feature.chathead.models.a) CollectionsKt.U(listA3)).getConversations();
            if (conversations3 == null) {
                conversations3 = EmptyList.f87280a;
            }
            if (conversations3.isEmpty()) {
                strValueOf = "";
            } else {
                strValueOf = String.valueOf(((in.swiggy.android.tejas.feature.chathead.models.c) CollectionsKt.U(conversations3)).getId());
            }
        }
        this.t = strValueOf;
        this.u = in.swiggy.android.feature.chatbubble.a.b();
        List listA4 = in.swiggy.android.feature.chatbubble.a.a();
        if (!listA4.isEmpty()) {
            List conversations4 = ((in.swiggy.android.tejas.feature.chathead.models.a) CollectionsKt.U(listA4)).getConversations();
            if (conversations4 == null) {
                conversations4 = EmptyList.f87280a;
            }
            if (!conversations4.isEmpty()) {
                strValueOf2 = String.valueOf(((in.swiggy.android.tejas.feature.chathead.models.c) CollectionsKt.U(conversations4)).getAvatarUrl());
            }
        }
        this.s = strValueOf2;
        String str = this.u;
        String str2 = this.t;
        l lVar = this.w;
        if (lVar == null) {
            Intrinsics.l("webConstants");
            throw null;
        }
        this.v = androidx.camera.camera2.internal.l.p(((in.swiggy.android.feature.web.a) lVar).n, str, RemoteSettings.FORWARD_SLASH_STRING, str2);
    }
}
