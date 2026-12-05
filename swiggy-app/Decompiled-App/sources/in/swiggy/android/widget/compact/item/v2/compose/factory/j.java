package in.swiggy.android.widget.compact.item.v2.compose.factory;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.ArrayMap;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.t0;
import androidx.camera.camera2.internal.u1;
import androidx.camera.core.imagecapture.o;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.r0;
import androidx.camera.core.impl.s1;
import androidx.camera.core.j1;
import androidx.camera.core.x0;
import androidx.core.view.k2;
import androidx.core.view.x;
import androidx.work.impl.model.p;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.config.a1;
import com.moengage.core.config.d1;
import com.moengage.core.internal.model.storage.SharedPrefState;
import com.moengage.core.internal.model.storage.StorageEncryptionState;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.push.PushManager;
import com.moengage.core.internal.push.base.PushBaseHandler;
import com.moengage.core.internal.storage.encrypted.EncryptedStorageHandler;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.payload.AbstractFileStore;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceClass;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.OpenItemV4ActualPricePosition;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.a0;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.v;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.y;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.z;
import in.swiggy.dls.giftstore_component_kit.product_item.model.TextElement;
import in.swiggy.dls.giftstore_component_kit.product_item.model.ThemeConfig;
import in.swiggy.dls.giftstore_component_kit.product_item.model.ViewTypeConfig;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.u;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public class j implements r0, androidx.compose.ui.text.android.selection.d, x, rx.b, u, in.swiggy.android.commonsui.ui.fragment.f, in.swiggy.android.commonsui.ui.fragment.c, in.swiggy.android.dls.imageloading.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69782a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f69783c;

    public j(int i2) {
        this.f69782a = i2;
        switch (i2) {
            case 4:
                break;
            case 5:
                this.b = new com.airbnb.lottie.value.b();
                this.f69783c = null;
                break;
            case 7:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.f69783c = new DataOutputStream(byteArrayOutputStream);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                this.b = kotlinx.coroutines.sync.d.a();
                this.f69783c = new LinkedHashMap();
                org.jetbrains.compose.resources.k.f90135a.add(this);
                break;
            default:
                this.b = new androidx.compose.ui.input.pointer.util.d();
                this.f69783c = new androidx.compose.ui.input.pointer.util.d();
                break;
        }
    }

    public static in.swiggy.android.widget.compact.item.compose.factory.j D() {
        return new in.swiggy.android.widget.compact.item.compose.factory.j((byte) 0, 10);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0302  */
    /* JADX WARN: Code duplicated, block: B:128:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:15:0x008a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0116  */
    /* JADX WARN: Code duplicated, block: B:52:0x018c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0206  */
    /* JADX WARN: Code duplicated, block: B:88:0x0281  */
    public static void E(Context context, t tVar, t tVar2, com.moengage.core.internal.storage.database.g gVar, com.moengage.core.internal.storage.database.g gVar2) {
        Throwable th;
        Cursor cursor;
        Throwable th2;
        Cursor cursor2;
        Throwable th3;
        Cursor cursor3;
        Throwable th4;
        Cursor cursor4;
        Throwable th5;
        Cursor cursor5;
        Throwable th6;
        Cursor cursor6;
        Throwable th7;
        Cursor cursor7;
        in.swiggy.android.widget.compact.item.compose.factory.j jVar = new in.swiggy.android.widget.compact.item.compose.factory.j(context, tVar, tVar2, gVar, gVar2);
        com.moengage.core.internal.repository.local.j jVar2 = (com.moengage.core.internal.repository.local.j) jVar.f69688c;
        com.moengage.core.internal.repository.local.j jVar3 = (com.moengage.core.internal.repository.local.j) jVar.b;
        Cursor cursorB = null;
        try {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(jVar, 4), 7);
            Cursor cursorB2 = gVar.b("ATTRIBUTE_CACHE", new com.google.android.gms.cloudmessaging.l(com.moengage.core.internal.storage.database.contract.a.f24581a, null, null, 0, 60));
            if (cursorB2 != null) {
                try {
                    if (cursorB2.moveToFirst()) {
                        do {
                            gVar2.a("ATTRIBUTE_CACHE", jVar2.c(jVar3.b(cursorB2)));
                        } while (cursorB2.moveToNext());
                    }
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(jVar, 5), 7);
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(jVar, 6), 7);
                    if (cursorB2 != null) {
                        cursorB2.close();
                    }
                } catch (Throwable th8) {
                    th = th8;
                    cursor = cursorB2;
                    try {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th, null, new com.moengage.core.internal.repository.local.d(jVar, 7), 4);
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(jVar, 6), 7);
                        if (cursor != null) {
                            cursor.close();
                        }
                    } catch (Throwable th9) {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(jVar, 6), 7);
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th9;
                    }
                }
            } else {
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(jVar, 5), 7);
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(jVar, 6), 7);
                if (cursorB2 != null) {
                    cursorB2.close();
                }
            }
        } catch (Throwable th10) {
            th = th10;
            cursor = null;
        }
        int i2 = 0;
        try {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(jVar, 13), 7);
            Cursor cursorB3 = gVar.b("KEY_VALUE_STORE", new com.google.android.gms.cloudmessaging.l(com.moengage.core.internal.storage.database.contract.b.f24585c, null, null, 0, 60));
            if (cursorB3 != null) {
                try {
                    if (cursorB3.moveToFirst()) {
                        do {
                            gVar2.a("KEY_VALUE_STORE", jVar2.i(jVar3.n(cursorB3)));
                        } while (cursorB3.moveToNext());
                    }
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(jVar, 24), 7);
                    if (cursorB3 != null) {
                        cursorB3.close();
                    }
                } catch (Throwable th11) {
                    th2 = th11;
                    cursor2 = cursorB3;
                    try {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th2, null, new com.moengage.core.internal.repository.local.d(jVar, 0), 4);
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                    } catch (Throwable th12) {
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th12;
                    }
                }
            } else {
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(jVar, 24), 7);
                if (cursorB3 != null) {
                    cursorB3.close();
                }
            }
        } catch (Throwable th13) {
            th2 = th13;
            cursor2 = null;
        }
        try {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(jVar, 1), 7);
            Cursor cursorB4 = gVar.b("DATAPOINTS", new com.google.android.gms.cloudmessaging.l(com.moengage.core.internal.storage.database.contract.b.b, null, null, 0, 60));
            if (cursorB4 != null) {
                try {
                    if (cursorB4.moveToFirst()) {
                        do {
                            gVar2.a("DATAPOINTS", jVar2.f(jVar3.k(cursorB4)));
                        } while (cursorB4.moveToNext());
                    }
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(jVar, 2), 7);
                    if (cursorB4 != null) {
                        cursorB4.close();
                    }
                } catch (Throwable th14) {
                    th3 = th14;
                    cursor3 = cursorB4;
                    try {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th3, null, new com.moengage.core.internal.repository.local.d(jVar, 3), 4);
                        if (cursor3 != null) {
                            cursor3.close();
                        }
                    } catch (Throwable th15) {
                        if (cursor3 != null) {
                            cursor3.close();
                        }
                        throw th15;
                    }
                }
            } else {
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(jVar, 2), 7);
                if (cursorB4 != null) {
                    cursorB4.close();
                }
            }
        } catch (Throwable th16) {
            th3 = th16;
            cursor3 = null;
        }
        try {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(jVar, 14), 7);
            Cursor cursorB5 = gVar.b("BATCH_DATA", new com.google.android.gms.cloudmessaging.l(com.moengage.core.internal.storage.database.contract.b.f24584a, null, null, 0, 60));
            if (cursorB5 != null) {
                try {
                    if (cursorB5.moveToFirst()) {
                        do {
                            gVar2.a("BATCH_DATA", jVar2.d(jVar3.a(cursorB5)));
                        } while (cursorB5.moveToNext());
                    }
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(jVar, 15), 7);
                    if (cursorB5 != null) {
                        cursorB5.close();
                    }
                } catch (Throwable th17) {
                    th4 = th17;
                    cursor4 = cursorB5;
                    try {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th4, null, new com.moengage.core.internal.repository.local.b(jVar, 16), 4);
                        if (cursor4 != null) {
                            cursor4.close();
                        }
                    } catch (Throwable th18) {
                        if (cursor4 != null) {
                            cursor4.close();
                        }
                        throw th18;
                    }
                }
            } else {
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(jVar, 15), 7);
                if (cursorB5 != null) {
                    cursorB5.close();
                }
            }
        } catch (Throwable th19) {
            th4 = th19;
            cursor4 = null;
        }
        try {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(jVar, 23), 7);
            Cursor cursorB6 = gVar.b("USERATTRIBUTES", new com.google.android.gms.cloudmessaging.l(com.moengage.core.internal.storage.database.contract.a.f24582c, null, null, 0, 60));
            if (cursorB6 != null) {
                try {
                    if (cursorB6.moveToFirst()) {
                        do {
                            gVar2.a("USERATTRIBUTES", jVar2.g(jVar3.m(cursorB6)));
                        } while (cursorB6.moveToNext());
                    }
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(jVar, 25), 7);
                    if (cursorB6 != null) {
                        cursorB6.close();
                    }
                } catch (Throwable th20) {
                    th5 = th20;
                    cursor5 = cursorB6;
                    try {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th5, null, new com.moengage.core.internal.repository.local.b(jVar, 26), 4);
                        if (cursor5 != null) {
                            cursor5.close();
                        }
                    } catch (Throwable th21) {
                        if (cursor5 != null) {
                            cursor5.close();
                        }
                        throw th21;
                    }
                }
            } else {
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(jVar, 25), 7);
                if (cursorB6 != null) {
                    cursorB6.close();
                }
            }
        } catch (Throwable th22) {
            th5 = th22;
            cursor5 = null;
        }
        try {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(jVar, 20), 7);
            Cursor cursorB7 = gVar.b("CRASH_DATA", new com.google.android.gms.cloudmessaging.l(com.moengage.core.internal.storage.database.contract.d.f24587a, null, null, 0, 60));
            if (cursorB7 != null) {
                try {
                    if (cursorB7.moveToFirst()) {
                        do {
                            jVar3.getClass();
                            com.moengage.core.internal.model.database.entity.c cVarJ = com.moengage.core.internal.repository.local.j.j(cursorB7);
                            jVar2.getClass();
                            gVar2.a("CRASH_DATA", com.moengage.core.internal.repository.local.j.e(cVarJ));
                        } while (cursorB7.moveToNext());
                    }
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(jVar, 21), 7);
                    if (cursorB7 != null) {
                        cursorB7.close();
                    }
                } catch (Throwable th23) {
                    th6 = th23;
                    cursor6 = cursorB7;
                    try {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th6, null, new com.moengage.core.internal.repository.local.b(jVar, 22), 4);
                        if (cursor6 != null) {
                            cursor6.close();
                        }
                    } catch (Throwable th24) {
                        if (cursor6 != null) {
                            cursor6.close();
                        }
                        throw th24;
                    }
                }
            } else {
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(jVar, 21), 7);
                if (cursorB7 != null) {
                    cursorB7.close();
                }
            }
        } catch (Throwable th25) {
            th6 = th25;
            cursor6 = null;
        }
        try {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(jVar, 27), 7);
            Cursor cursorB8 = gVar.b("SYNCED_CRASHES", new com.google.android.gms.cloudmessaging.l(com.moengage.core.internal.storage.database.contract.d.b, null, null, 0, 60));
            if (cursorB8 != null) {
                try {
                    if (cursorB8.moveToFirst()) {
                        while (true) {
                            jVar3.getClass();
                            int i3 = cursorB8.getInt(i2);
                            String string = cursorB8.getString(1);
                            string.getClass();
                            long j2 = cursorB8.getLong(2);
                            jVar2.getClass();
                            ContentValues contentValues = new ContentValues();
                            if (i3 != -1) {
                                contentValues.put("_id", Integer.valueOf(i3));
                            }
                            contentValues.put("trace", string);
                            contentValues.put("synced_time", Long.valueOf(j2));
                            gVar2.a("SYNCED_CRASHES", contentValues);
                            if (!cursorB8.moveToNext()) {
                                break;
                            } else {
                                i2 = 0;
                            }
                        }
                    }
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(jVar, 28), 7);
                    if (cursorB8 != null) {
                        cursorB8.close();
                    }
                } catch (Throwable th26) {
                    cursor7 = cursorB8;
                    th7 = th26;
                    try {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th7, null, new com.moengage.core.internal.repository.local.b(jVar, 29), 4);
                        if (cursor7 != null) {
                            cursor7.close();
                        }
                    } catch (Throwable th27) {
                        if (cursor7 != null) {
                            cursor7.close();
                        }
                        throw th27;
                    }
                }
            } else {
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(jVar, 28), 7);
                if (cursorB8 != null) {
                    cursorB8.close();
                }
            }
        } catch (Throwable th28) {
            th7 = th28;
            cursor7 = null;
        }
        try {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(jVar, 17), 7);
            cursorB = gVar.b("CUSTOM_DEVICE_ATTRIBUTES", new com.google.android.gms.cloudmessaging.l(com.moengage.core.internal.storage.database.contract.a.b, null, null, 0, 60));
            if (cursorB != null && cursorB.moveToFirst()) {
                do {
                    gVar2.a("CUSTOM_DEVICE_ATTRIBUTES", jVar2.h(jVar3.l(cursorB)));
                } while (cursorB.moveToNext());
            }
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(jVar, 18), 7);
            if (cursorB != null) {
                cursorB.close();
            }
        } catch (Throwable th29) {
            try {
                com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th29, null, new com.moengage.core.internal.repository.local.b(jVar, 19), 4);
                if (cursorB != null) {
                }
            } catch (Throwable th30) {
                if (cursorB != null) {
                    cursorB.close();
                }
                throw th30;
            }
        }
        com.moengage.core.internal.cards.a.a();
        int i4 = com.moengage.core.internal.inapp.a.f24128a;
        int i5 = com.moengage.core.internal.inbox.a.f24129a;
        PushBaseHandler pushBaseHandler = PushManager.f24487a;
        if (pushBaseHandler != null) {
            pushBaseHandler.onDatabaseMigration(context, tVar, tVar2, gVar, gVar2);
        }
        if (com.moengage.core.internal.rtt.a.f24562a.getF87262a() != null) {
            defpackage.e.c();
            return;
        }
        Lazy lazy = com.moengage.core.internal.triggerevaluator.a.f24602a;
        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.storage.preference.a(11), 7);
        if (com.moengage.core.internal.triggerevaluator.a.f24602a.getF87262a() == null) {
            com.moengage.core.internal.campaignscore.b.a(tVar2, gVar, gVar2);
        } else {
            defpackage.e.c();
        }
    }

    public static TextColor u(TextElement textElement) {
        switch (in.swiggy.dls.giftstore_component_kit.product_item.styleProvider.b.b[textElement.ordinal()]) {
            case 1:
                return TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            case 2:
                return TextColor.TEXT_COLOR_MED_EMPHASIS;
            case 3:
                return TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            case 4:
                return TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            case 5:
                return TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            case 6:
                return TextColor.TEXT_COLOR_MED_EMPHASIS;
            default:
                p.j();
                return null;
        }
    }

    public void A(SharedPrefState sharedPrefState) {
        Context context = (Context) this.b;
        t tVar = (t) this.f69783c;
        sharedPrefState.getClass();
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(this, 11), 7);
            if (sharedPrefState == SharedPrefState.NON_ENCRYPTED && !tVar.b.g().f23932a.f23923a) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(this, 15), 7);
                return;
            }
            SharedPreferences sharedPreferencesT = t(sharedPrefState);
            if (sharedPreferencesT == null) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(this, 16), 7);
                return;
            }
            com.moengage.core.internal.storage.preference.c cVarC = com.moengage.core.internal.storage.h.c(context, tVar);
            Map<String, ?> all = sharedPreferencesT.getAll();
            com.facebook.appevents.cloudbridge.c.w(context, com.moengage.core.internal.storage.i.f24597a[sharedPrefState.ordinal()] == 1 ? "pref_moe" : "pref_moe_encrypted").edit().clear().commit();
            all.getClass();
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    key.getClass();
                    cVarC.putString(key, (String) value);
                } else if (value instanceof Set) {
                    if (!((Collection) value).isEmpty()) {
                        key.getClass();
                        cVarC.putStringSet(key, (Set) value);
                    }
                } else if (value instanceof Integer) {
                    key.getClass();
                    cVarC.b(((Number) value).intValue(), key);
                } else if (value instanceof Long) {
                    key.getClass();
                    cVarC.p(((Number) value).longValue(), key);
                } else if (value instanceof Float) {
                    key.getClass();
                    cVarC.D(((Number) value).floatValue(), key);
                } else if (value instanceof Boolean) {
                    key.getClass();
                    cVarC.putBoolean(key, ((Boolean) value).booleanValue());
                }
            }
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(this, 17), 7);
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.local.d(this, 18), 4);
        }
    }

    public void B(SharedPrefState sharedPrefState) {
        sharedPrefState.getClass();
        t tVar = (t) this.f69783c;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(this, 19), 7);
        A(sharedPrefState);
        z(StorageEncryptionState.NON_ENCRYPTED);
        com.google.android.play.core.integrity.d dVar = com.moengage.core.internal.storage.h.f24596a;
        String str = tVar.f24462a.f24344a;
        str.getClass();
        com.moengage.core.internal.storage.h.f24596a.m(str);
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(this, 20), 7);
    }

    public void C() {
        t tVar = (t) this.f69783c;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(this, 22), 7);
        z(StorageEncryptionState.ENCRYPTED);
        com.google.android.play.core.integrity.d dVar = com.moengage.core.internal.storage.h.f24596a;
        String str = tVar.f24462a.f24344a;
        str.getClass();
        com.moengage.core.internal.storage.h.f24596a.m(str);
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(this, 12), 7);
    }

    public com.google.android.exoplayer2.util.a F() throws IOException {
        File file = (File) this.f69783c;
        File file2 = (File) this.b;
        if (file2.exists()) {
            if (file.exists()) {
                file2.delete();
            } else if (!file2.renameTo(file)) {
                String strValueOf = String.valueOf(file2);
                String strValueOf2 = String.valueOf(file);
                StringBuilder sb = new StringBuilder(strValueOf2.length() + strValueOf.length() + 37);
                sb.append("Couldn't rename file ");
                sb.append(strValueOf);
                sb.append(" to backup file ");
                sb.append(strValueOf2);
                LogInstrumentation.w("AtomicFile", sb.toString());
            }
        }
        try {
            return new com.google.android.exoplayer2.util.a(file2);
        } catch (FileNotFoundException e2) {
            File parentFile = file2.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                String strValueOf3 = String.valueOf(file2);
                StringBuilder sb2 = new StringBuilder(strValueOf3.length() + 16);
                sb2.append("Couldn't create ");
                sb2.append(strValueOf3);
                throw new IOException(sb2.toString(), e2);
            }
            try {
                return new com.google.android.exoplayer2.util.a(file2);
            } catch (FileNotFoundException e3) {
                String strValueOf4 = String.valueOf(file2);
                StringBuilder sb3 = new StringBuilder(strValueOf4.length() + 16);
                sb3.append("Couldn't create ");
                sb3.append(strValueOf4);
                throw new IOException(sb3.toString(), e3);
            }
        }
    }

    public int G(CharSequence charSequence, int i2, float f2, Font font, float f3) {
        if (charSequence.length() == 0) {
            return 0;
        }
        if (i2 <= 0) {
            return 1;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) this.b)).t() * f2);
        textPaint.setTypeface(((in.swiggy.android.commonsui.view.fonts.d) this.f69783c).a(font));
        textPaint.setLetterSpacing(f3);
        return new StaticLayout(charSequence, textPaint, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false).getLineCount();
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        ImageView imageView = (ImageView) this.b;
        if (Intrinsics.e(imageView.getTag(imageView.getId()), (String) this.f69783c)) {
            imageView.setVisibility(8);
        }
    }

    @Override // androidx.camera.core.impl.r0
    public x0 a() {
        return q(((u1) this.b).a());
    }

    @Override // androidx.camera.core.impl.r0
    public int b() {
        return ((u1) this.b).b();
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        String packageName;
        Intent intent;
        switch (this.f69782a) {
            case 18:
                ((in.swiggy.android.feature.cart.callbacks.a) this.b).d((in.swiggy.android.feature.cart.clear.c) this.f69783c);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Function0) this.b).invoke();
                break;
            default:
                ((CustomDialogV4) this.b).dismiss();
                AppCompatActivity appCompatActivity = (AppCompatActivity) this.f69783c;
                Context applicationContext = appCompatActivity.getApplicationContext();
                if (applicationContext == null || (packageName = applicationContext.getPackageName()) == null) {
                    packageName = "in.swiggy.android";
                }
                try {
                    intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:".concat(packageName)));
                } catch (ActivityNotFoundException e2) {
                    intent = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
                    w.l("ReferralPermissionsUtil", e2);
                }
                appCompatActivity.startActivity(intent);
                break;
        }
    }

    @Override // androidx.camera.core.impl.r0
    public void close() {
        ((u1) this.b).close();
    }

    @Override // androidx.camera.core.impl.r0
    public void d() {
        ((u1) this.b).d();
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
        switch (this.f69782a) {
            case 18:
                ((in.swiggy.android.feature.cart.callbacks.a) this.b).a((in.swiggy.android.feature.cart.clear.c) this.f69783c);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Function0) this.f69783c).invoke();
                break;
            default:
                ((CustomDialogV4) this.b).dismiss();
                break;
        }
    }

    @Override // rx.b
    public void f(rx.j jVar) {
        try {
            com.wibmo.threeds2.sdk.impl.e.a((com.wibmo.threeds2.sdk.impl.e) this.f69783c, (Activity) this.b);
            jVar.onNext(new Boolean(true));
        } catch (Throwable th) {
            try {
                LogInstrumentation.e("wibmo.3dssdk.Txn", "Error: " + th, th);
                jVar.onError(th);
            } finally {
                jVar.d();
            }
        }
    }

    @Override // androidx.compose.ui.text.android.selection.d
    public int g(int i2) {
        CharSequence charSequence = (CharSequence) this.b;
        do {
            i2 = ((androidx.activity.result.i) this.f69783c).q(i2);
            if (i2 == -1 || i2 == charSequence.length()) {
                return -1;
            }
        } while (Character.isWhitespace(charSequence.charAt(i2)));
        return i2;
    }

    @Override // androidx.camera.core.impl.r0
    public int getHeight() {
        return ((u1) this.b).getHeight();
    }

    @Override // androidx.camera.core.impl.r0
    public Surface getSurface() {
        return ((u1) this.b).getSurface();
    }

    @Override // androidx.camera.core.impl.r0
    public int getWidth() {
        return ((u1) this.b).getWidth();
    }

    @Override // androidx.core.view.x
    public k2 h(View view, k2 k2Var) {
        t0 t0Var = (t0) this.b;
        com.google.android.exoplayer2.audio.d dVar = (com.google.android.exoplayer2.audio.d) this.f69783c;
        int i2 = dVar.f16956a;
        int i3 = dVar.b;
        int i4 = dVar.f16957c;
        boolean z = t0Var.f317a;
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) t0Var.b;
        bottomSheetBehavior.r = k2Var.d();
        boolean zC = com.facebook.appevents.c.C(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        boolean z2 = bottomSheetBehavior.f21945m;
        if (z2) {
            int iA = k2Var.a();
            bottomSheetBehavior.q = iA;
            paddingBottom = iA + i4;
        }
        if (bottomSheetBehavior.n) {
            paddingLeft = k2Var.b() + (zC ? i3 : i2);
        }
        if (bottomSheetBehavior.o) {
            if (!zC) {
                i2 = i3;
            }
            paddingRight = k2Var.c() + i2;
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        if (z) {
            bottomSheetBehavior.f21943k = k2Var.f9964a.i().f9753d;
        }
        if (!z2 && !z) {
            return k2Var;
        }
        bottomSheetBehavior.U(false);
        return k2Var;
    }

    @Override // androidx.compose.ui.text.android.selection.d
    public int i(int i2) {
        do {
            i2 = ((androidx.activity.result.i) this.f69783c).u(i2);
            if (i2 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.b).charAt(i2)));
        return i2;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        ImageView imageView = (ImageView) this.b;
        if (Intrinsics.e(imageView.getTag(imageView.getId()), (String) this.f69783c)) {
            imageView.setVisibility(0);
        }
    }

    @Override // androidx.compose.ui.text.android.selection.d
    public int k(int i2) {
        do {
            i2 = ((androidx.activity.result.i) this.f69783c).q(i2);
            if (i2 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.b).charAt(i2 - 1)));
        return i2;
    }

    @Override // androidx.camera.core.impl.r0
    public int l() {
        return ((u1) this.b).l();
    }

    @Override // androidx.camera.core.impl.r0
    public void m(q0 q0Var, Executor executor) {
        ((u1) this.b).m(new androidx.camera.camera2.interop.d(3, this, q0Var), executor);
    }

    @Override // androidx.compose.ui.text.android.selection.d
    public int n(int i2) {
        do {
            i2 = ((androidx.activity.result.i) this.f69783c).u(i2);
            if (i2 == -1 || i2 == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.b).charAt(i2 - 1)));
        return i2;
    }

    @Override // androidx.camera.core.impl.r0
    public x0 o() {
        return q(((u1) this.b).o());
    }

    @Override // io.reactivex.u
    public void onError(Throwable th) {
        switch (this.f69782a) {
            case 15:
                th.getClass();
                kotlinx.coroutines.m mVar = (kotlinx.coroutines.m) this.f69783c;
                if (mVar.x()) {
                    kotlin.k kVar = Result.b;
                    mVar.resumeWith(new Result.Failure(th));
                }
                break;
            default:
                ((u) this.b).onError(th);
                break;
        }
    }

    @Override // io.reactivex.u
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        switch (this.f69782a) {
            case 15:
                bVar.getClass();
                DisposableHelper.set(((io.reactivex.disposables.d) this.b).f86433a, bVar);
                break;
            default:
                ((u) this.b).onSubscribe(bVar);
                break;
        }
    }

    @Override // io.reactivex.u
    public void onSuccess(Object obj) {
        switch (this.f69782a) {
            case 15:
                obj.getClass();
                kotlinx.coroutines.m mVar = (kotlinx.coroutines.m) this.f69783c;
                if (mVar.x()) {
                    kotlin.k kVar = Result.b;
                    mVar.resumeWith(obj);
                }
                break;
            default:
                try {
                    Object objApply = ((io.reactivex.functions.c) this.f69783c).apply(obj);
                    io.reactivex.internal.functions.d.b(objApply, "The mapper function returned a null value.");
                    ((u) this.b).onSuccess(objApply);
                } catch (Throwable th) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                    onError(th);
                    return;
                }
                break;
        }
    }

    public int p(in.swiggy.android.widget.grid.open.item.v4.compose.kit.k kVar, int i2, boolean z) {
        int iD;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.p pVar;
        int iD2;
        int iB;
        float f2;
        int iD3;
        int iD4;
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) this.b;
        z zVar = kVar.f72652e;
        a0 a0Var = kVar.f72659l;
        if (zVar.f72730a.length() == 0) {
            iD = 0;
        } else {
            iD = r.d(G(zVar.f72730a, i2, z ? 14.0f : 13.0f, Font.DLSGilroyMedium, -0.016923336f), 1, 3);
        }
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.p pVar2 = kVar.p;
        if (pVar2 == null || pVar2.f72678a.length() == 0) {
            pVar = pVar2;
            iD2 = 0;
        } else {
            pVar = pVar2;
            iD2 = r.d(G(pVar2.f72678a, i2 - kotlin.math.c.b(((in.swiggy.android.commons.utils.contextservice.b) cVar).t() * 10.0f), z ? 11.0f : 10.0f, Font.DLSGilroyBold, 0.030048078f), 1, 2);
        }
        float fT = ((in.swiggy.android.commons.utils.contextservice.b) cVar).t();
        String str = kVar.f72653f.b;
        boolean z2 = str == null || StringsKt.T(str);
        String str2 = a0Var != null ? a0Var.f72619a : null;
        boolean z3 = str2 == null || StringsKt.T(str2);
        String str3 = a0Var != null ? a0Var.f72620c : null;
        boolean z4 = str3 == null || StringsKt.T(str3);
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.l lVar = kVar.f72660m;
        boolean z5 = zVar.b || zVar.f72731c || !kVar.n.isEmpty();
        boolean zIsEmpty = kVar.o.isEmpty();
        y yVar = kVar.f72654g;
        boolean z6 = kVar.s;
        boolean z7 = pVar != null;
        String str4 = pVar != null ? pVar.b : null;
        boolean z8 = str4 == null || StringsKt.T(str4);
        String str5 = kVar.q;
        boolean z9 = str5 == null || StringsKt.T(str5);
        yVar.getClass();
        float f3 = 6.0f * fT;
        int iB2 = kotlin.math.c.b(f3) + kotlin.math.c.b(i2 * 1.1743f);
        if (!z2) {
            iB2 = s.D(fT, 12.0f, 13.0f, z) + iB2;
        }
        int iMax = Math.max(!z3 ? kotlin.math.c.b(12.0f * fT) : 0, !z4 ? s.D(fT, 12.0f, 13.0f, z) : 0);
        int iB3 = iB2 + iMax;
        float f4 = 2.0f;
        if (!z2 && iMax > 0) {
            iB3 = kotlin.math.c.b(2.0f * fT) + iB3;
        }
        if (iD > 0) {
            if (iD == 1) {
                iD4 = s.D(fT, 17.0f, 18.0f, z);
            } else if (iD != 2) {
                iD4 = iD != 3 ? 0 : s.D(fT, 49.0f, 52.0f, z);
            } else {
                iD4 = s.D(fT, 33.0f, 35.0f, z);
            }
            iB3 = kotlin.math.c.b(f4 * fT) + iB3 + iD4;
        } else {
            f4 = 2.0f;
        }
        if (lVar != null) {
            int iD5 = s.D(fT, 12.0f, 13.0f, z);
            if (lVar.f72665f) {
                iD5 = kotlin.math.c.b(19.0f * fT);
            } else if (lVar.f72664e != null) {
                iD5 = Math.max(kotlin.math.c.b(4.0f * fT) + iD5, kotlin.math.c.b(18.0f * fT)) + (z ? 0 : kotlin.math.c.b(4.0f * fT));
            }
            iB3 += iD5;
            if (iD > 0) {
                iB3 = kotlin.math.c.b(4.0f * fT) + iB3;
            }
        }
        if (z5) {
            iB3 = kotlin.math.c.b(23.0f * fT) + iB3;
        }
        String str6 = yVar.f72718a;
        boolean z10 = yVar.f72729m;
        v vVar = yVar.f72728l;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.r rVar = yVar.f72727k;
        String str7 = yVar.f72719c;
        String str8 = yVar.b;
        boolean z11 = ((str6 == null || StringsKt.T(str6)) && (str8 == null || StringsKt.T(str8)) && ((str7 == null || StringsKt.T(str7)) && rVar == null && vVar == null && !z10)) ? false : true;
        if (!zIsEmpty || z11 || z7 || !z8) {
            iB3 = kotlin.math.c.b(f3) + iB3;
        }
        if (!zIsEmpty) {
            iB3 = s.D(fT, 14.0f, 15.0f, z) + iB3;
        }
        if (z10 || vVar != null || ((rVar != null && rVar.f72688e) || rVar != null)) {
            iB = kotlin.math.c.b(43.0f * fT);
        } else {
            int iD6 = (str6 == null || StringsKt.T(str6)) ? 0 : s.D(fT, 17.0f, 18.0f, z);
            int iD7 = (str8 == null || StringsKt.T(str8)) ? 0 : s.D(fT, 12.0f, 13.0f, z);
            int iMax2 = Math.max(Math.max(iD6, iD7), (!z6 || str6 == null || StringsKt.T(str6)) ? 0 : kotlin.math.c.b(22.0f * fT));
            if (yVar.f72720d != OpenItemV4ActualPricePosition.BELOW) {
                iD7 = 0;
            }
            iB = iD7 + iMax2 + (iMax2 > 0 ? kotlin.math.c.b(f4 * fT) : 0);
        }
        int iB4 = iB3 + iB;
        if (str7 == null || StringsKt.T(str7)) {
            f2 = 13.0f;
        } else {
            f2 = 13.0f;
            iB4 = s.D(fT, 13.0f, 14.0f, z) + iB4;
        }
        if (!z8) {
            iB4 = s.D(fT, 12.0f, f2, z) + iB4;
        }
        if (z7) {
            if (iD2 != 1) {
                iD3 = iD2 != 2 ? 0 : s.D(fT, 24.0f, 25.0f, z);
            } else {
                iD3 = s.D(fT, 12.0f, 13.0f, z);
            }
            iB4 += iD3;
        }
        if (z7 || !z8) {
            iB4 = kotlin.math.c.b(1.0f * fT) + iB4;
        }
        return !z9 ? s.D(fT, 16.0f, 17.0f, z) + iB4 : iB4;
    }

    public j1 q(x0 x0Var) {
        s1 s1Var;
        if (x0Var == null) {
            return null;
        }
        if (((o) this.f69783c) == null) {
            s1Var = s1.b;
        } else {
            o oVar = (o) this.f69783c;
            Pair pair = new Pair(oVar.f1389h, oVar.f1390i.get(0));
            s1 s1Var2 = s1.b;
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put((String) pair.first, pair.second);
            s1Var = new s1(arrayMap);
        }
        this.f69783c = null;
        return new j1(x0Var, new Size(x0Var.getWidth(), x0Var.getHeight()), new androidx.camera.core.internal.c(new androidx.camera.core.streamsharing.h(null, s1Var, x0Var.T0().getTimestamp())));
    }

    public void r(com.google.android.exoplayer2.decoder.d dVar) {
        synchronized (dVar) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new com.google.android.exoplayer2.audio.p(this, dVar, 1));
        }
    }

    public byte[] s(EventMessage eventMessage) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.f69783c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(eventMessage.f17960a);
            dataOutputStream.writeByte(0);
            String str = eventMessage.b;
            if (str == null) {
                str = "";
            }
            dataOutputStream.writeBytes(str);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(eventMessage.f17961c);
            dataOutputStream.writeLong(eventMessage.f17962d);
            dataOutputStream.write(eventMessage.f17963e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            kotlinx.io.a.n(e2);
            return null;
        }
    }

    public SharedPreferences t(SharedPrefState sharedPrefState) {
        Context context = (Context) this.b;
        sharedPrefState.getClass();
        t tVar = (t) this.f69783c;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.storage.d(this, sharedPrefState, 1), 7);
        int i2 = com.moengage.core.internal.storage.g.b[sharedPrefState.ordinal()];
        if (i2 == 1) {
            return com.facebook.appevents.cloudbridge.c.w(context, "pref_moe");
        }
        if (i2 != 2) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(this, 21), 7);
            return null;
        }
        EncryptedStorageHandler encryptedStorageHandler = com.moengage.core.internal.storage.encrypted.a.f24594a;
        com.moengage.core.internal.model.j jVar = tVar.f24462a;
        context.getClass();
        EncryptedStorageHandler encryptedStorageHandler2 = com.moengage.core.internal.storage.encrypted.a.f24594a;
        if (encryptedStorageHandler2 != null) {
            return encryptedStorageHandler2.getEncryptedSharedPreference(context, jVar);
        }
        return null;
    }

    public String toString() {
        switch (this.f69782a) {
            case 10:
                return String.format("SplitInstallRequest{modulesNames=%s,languages=%s}", (ArrayList) this.b, (ArrayList) this.f69783c);
            default:
                return super.toString();
        }
    }

    public String v() {
        return (String) ((Lazy) this.f69783c).getF87262a();
    }

    public Object w(com.airbnb.lottie.value.b bVar) {
        return this.f69783c;
    }

    public Object x(float f2, float f3, Object obj, Object obj2, float f4, float f5, float f6) {
        com.airbnb.lottie.value.b bVar = (com.airbnb.lottie.value.b) this.b;
        bVar.f14587a = f2;
        bVar.b = f3;
        bVar.f14588c = obj;
        bVar.f14589d = obj2;
        bVar.f14590e = f4;
        bVar.f14591f = f5;
        bVar.f14592g = f6;
        return w(bVar);
    }

    public void y(int i2, PerformanceLevel performanceLevel, Map map) {
        performanceLevel.getClass();
        map.getClass();
        ((LinkedHashMap) this.b).putAll(map);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        PerformanceClass.Companion.getClass();
        linkedHashMap.put("perf_class", in.swiggy.android.perfkit.perfprofiling.constants.a.a(i2));
        linkedHashMap.put(FirebaseAnalytics.Param.LEVEL, performanceLevel.name());
        linkedHashMap.putAll(map);
        ((in.swiggy.android.analytics.newrelic.b) this.f69783c).a("perf_profiling_performance_changed", linkedHashMap);
    }

    public void z(StorageEncryptionState storageEncryptionState) {
        boolean z;
        String str;
        Context context = (Context) this.b;
        t tVar = (t) this.f69783c;
        com.moengage.core.internal.model.j jVar = tVar.f24462a;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(13, this, storageEncryptionState), 7);
            com.moengage.core.internal.initialisation.d dVar = new com.moengage.core.internal.initialisation.d(jVar.f24344a);
            int[] iArr = com.moengage.core.internal.storage.g.f24595a;
            int i2 = iArr[storageEncryptionState.ordinal()];
            if (i2 == 1) {
                z = true;
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                z = false;
            }
            dVar.f24142k.c(new d1(new a1(z)), com.moengage.core.internal.initialisation.d.q[7]);
            dVar.j(tVar.b.c());
            t tVar2 = new t(jVar, dVar);
            com.moengage.core.internal.storage.database.g gVar = new com.moengage.core.internal.storage.database.g(context, tVar2);
            com.moengage.core.internal.storage.database.g gVar2 = new com.moengage.core.internal.storage.database.g(context, tVar);
            int i3 = iArr[storageEncryptionState.ordinal()];
            if (i3 == 1) {
                com.moengage.core.internal.campaignscore.b.a(tVar, gVar, gVar2);
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                E(context, tVar2, tVar, gVar, gVar2);
            }
            ((com.moengage.core.internal.storage.database.f) gVar.f24592a.b).getWritableDatabase().close();
            ((com.moengage.core.internal.storage.database.f) gVar2.f24592a.b).getWritableDatabase().close();
            int i4 = iArr[storageEncryptionState.ordinal()];
            if (i4 == 1) {
                str = "MOEInteractions_Encrypted";
            } else {
                if (i4 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "MOEInteractions";
            }
            context.deleteDatabase(str);
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(this, 13), 7);
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.local.d(this, 14), 4);
        }
    }

    public j(com.payu.threedsui.uiCustomisation.c cVar) {
        this.f69782a = 12;
        this.b = cVar.f25281a;
        this.f69783c = cVar.b;
    }

    public j(com.wibmo.threeds2.sdk.impl.e eVar, Activity activity) {
        this.f69782a = 14;
        this.f69783c = eVar;
        this.b = activity;
    }

    public /* synthetic */ j(in.swiggy.android.widget.compact.item.compose.factory.j jVar) {
        this.f69782a = 10;
        this.b = new ArrayList((ArrayList) jVar.b);
        this.f69783c = new ArrayList((ArrayList) jVar.f69688c);
    }

    public j(Context context) {
        this.f69782a = 13;
        context.getClass();
        this.b = context;
        this.f69783c = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(this, 8));
    }

    public j(IFeatureFlags iFeatureFlags) {
        this.f69782a = 23;
        iFeatureFlags.getClass();
        this.b = iFeatureFlags;
        this.f69783c = LazyKt.lazy(new in.swiggy.android.widget.instamart.item.component.reels.b(this, 13));
    }

    public j(ThemeConfig themeConfig, ViewTypeConfig viewTypeConfig) {
        this.f69782a = 25;
        themeConfig.getClass();
        viewTypeConfig.getClass();
        this.b = themeConfig;
        this.f69783c = viewTypeConfig;
    }

    public j(in.swiggy.android.discovery.timetracker.a aVar) {
        this.f69782a = 17;
        aVar.getClass();
        this.b = aVar;
        this.f69783c = kotlin.collections.a0.j("food-page", "menu", "search-pl", "landing-page-", "collection", "DO-Home", in.swiggy.android.constants.h.a("cart"));
    }

    public /* synthetic */ j(int i2, Object obj, Object obj2) {
        this.f69782a = i2;
        this.b = obj;
        this.f69783c = obj2;
    }

    public j(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commonsui.view.fonts.d dVar) {
        this.f69782a = 22;
        cVar.getClass();
        dVar.getClass();
        this.b = cVar;
        this.f69783c = dVar;
    }

    public j(Object obj) {
        this.f69782a = 5;
        this.b = new com.airbnb.lottie.value.b();
        this.f69783c = obj;
    }

    public j(Context context, t tVar) {
        this.f69782a = 11;
        context.getClass();
        this.b = context;
        this.f69783c = tVar;
    }

    public j(File file) {
        this.f69782a = 8;
        this.b = file;
        this.f69783c = new File(String.valueOf(file.getPath()).concat(AbstractFileStore.BAK_SUFFIX));
    }

    public j(u1 u1Var) {
        this.f69782a = 1;
        this.b = u1Var;
    }

    public j(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar) {
        this.f69782a = 0;
        cVar.getClass();
        kVar.getClass();
        this.b = cVar;
        this.f69783c = kVar;
    }
}
