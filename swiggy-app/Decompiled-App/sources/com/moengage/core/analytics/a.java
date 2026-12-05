package com.moengage.core.analytics;

import android.content.Context;
import android.location.Location;
import androidx.work.impl.d;
import androidx.work.impl.model.j;
import com.moengage.core.internal.data.b;
import com.moengage.core.internal.executor.e;
import com.moengage.core.internal.f;
import com.moengage.core.internal.h;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.AttributeType;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.q;
import com.moengage.core.model.AppStatus;
import com.moengage.core.model.data.UserAttributeLevel;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static void a(Context context, AppStatus appStatus) {
        context.getClass();
        appStatus.getClass();
        t tVar = q.f24491c;
        if (tVar == null) {
            return;
        }
        f fVarC = h.c(tVar);
        t tVar2 = fVarC.f24093a;
        try {
            tVar2.c().e(new e("INSTALL_UPDATE_TASK", true, new d(7, fVarC, context, appStatus)));
        } catch (Throwable th) {
            g.a(tVar2.a(), 1, th, null, new com.moengage.campaigns.core.internal.ulink.e(fVarC, 11), 4);
        }
    }

    public static void b(Context context, String str) {
        context.getClass();
        str.getClass();
        t tVar = q.f24491c;
        if (tVar == null) {
            return;
        }
        f fVarC = h.c(tVar);
        com.moengage.core.internal.model.d dVar = new com.moengage.core.internal.model.d("USER_ATTRIBUTE_UNIQUE_ID", str, AttributeType.GENERAL);
        try {
            j jVar = fVarC.b;
            jVar.getClass();
            ((t) jVar.f12629a).c().e(new e("SET_UNIQUE_ID", false, new b(jVar, context, dVar, 0)));
        } catch (Throwable th) {
            g.a(fVarC.f24093a.a(), 1, th, null, new com.moengage.campaigns.core.internal.ulink.e(fVarC, 12), 4);
        }
    }

    public static void c(Context context, com.moengage.core.internal.model.d dVar, t tVar) {
        f fVarC = h.c(tVar);
        context.getClass();
        try {
            j jVar = fVarC.b;
            jVar.getClass();
            ((t) jVar.f12629a).c().e(new e("TRACK_ATTRIBUTE", false, new androidx.camera.camera2.internal.compat.g(28, jVar, context, dVar)));
        } catch (Throwable th) {
            g.a(fVarC.f24093a.a(), 1, th, null, new com.moengage.campaigns.core.internal.repository.local.a(fVarC, 22), 4);
        }
    }

    public static void d(Context context, String str, Object obj, String str2, int i2) {
        AttributeType attributeType;
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        UserAttributeLevel userAttributeLevel = UserAttributeLevel.PROJECT;
        context.getClass();
        str.getClass();
        obj.getClass();
        userAttributeLevel.getClass();
        Object obj2 = q.f24490a;
        t tVarB = str2 != null ? q.b(str2) : q.f24491c;
        if (tVarB == null) {
            return;
        }
        try {
            if (obj instanceof Date) {
                attributeType = AttributeType.TIMESTAMP;
            } else {
                attributeType = ((obj instanceof Location) || (obj instanceof com.moengage.core.model.d)) ? AttributeType.LOCATION : AttributeType.GENERAL;
            }
            c(context, new com.moengage.core.internal.model.d(str, obj, attributeType, userAttributeLevel), tVarB);
        } catch (Throwable th) {
            g.a(tVarB.a(), 1, th, null, new com.moengage.campaigns.core.internal.repository.local.a(10), 4);
        }
    }
}
