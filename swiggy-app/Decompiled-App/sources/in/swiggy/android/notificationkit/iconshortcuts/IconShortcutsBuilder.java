package in.swiggy.android.notificationkit.iconshortcuts;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.app.a1;
import androidx.core.app.g0;
import androidx.core.app.z;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import defpackage.e;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.ranges.IntRange;
import kotlin.ranges.j;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import org.slf4j.helpers.g;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0002@AB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0018\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u0013H\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010'\u001a\u0004\u0018\u00010&*\u00020$2\u0006\u0010%\u001a\u00020\u0016H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u0004\u0018\u00010!2\u0006\u0010)\u001a\u00020&H\u0002¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020,2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b1\u00102J\u001f\u00108\u001a\u00020\u00162\u0006\u00104\u001a\u00020\u00162\u0006\u00105\u001a\u00020\u0016H\u0001¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010:R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010;R\u0014\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006B"}, d2 = {"Lin/swiggy/android/notificationkit/iconshortcuts/IconShortcutsBuilder;", "", "Landroid/content/Context;", LogCategory.CONTEXT, "Lin/swiggy/android/notificationkit/interfaces/a;", "deeplinkIntentProvider", "Ldagger/a;", "Lin/swiggy/android/analytics/interfaces/a;", "eventHandler", "<init>", "(Landroid/content/Context;Lin/swiggy/android/notificationkit/interfaces/a;Ldagger/a;)V", "Landroid/os/Bundle;", PaymentConstants.PAYLOAD, "", "buildAndShowInternal", "(Landroid/os/Bundle;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Landroid/app/PendingIntent;", "buildContainerClickPendingIntent", "(Landroid/os/Bundle;)Landroid/app/PendingIntent;", "", "itemId", "actionValue", "", "requestCode", "buildIconClickPendingIntent", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;I)Landroid/app/PendingIntent;", "Landroid/content/Intent;", "intent", "putAnalyticsExtras", "(Landroid/content/Intent;Landroid/os/Bundle;)V", "ensureChannelExists", "()V", PaymentConstants.URL, "Landroid/graphics/Bitmap;", "downloadBitmap", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "Ljava/io/InputStream;", "maxBytes", "", "readBoundedBytes", "(Ljava/io/InputStream;I)[B", "bytes", "decodeSampledBitmap", "([B)Landroid/graphics/Bitmap;", "", "isForThisTemplate", "(Landroid/os/Bundle;)Z", "buildAndShow", "(Landroid/os/Bundle;)V", "normalizePayload$notification_kit", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "normalizePayload", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "computeInSampleSize$notification_kit", "(II)I", "computeInSampleSize", "Landroid/content/Context;", "Lin/swiggy/android/notificationkit/interfaces/a;", "Ldagger/a;", "Lkotlinx/coroutines/d0;", AuthorizationResponseParser.SCOPE, "Lkotlinx/coroutines/d0;", "Companion", "in/swiggy/android/notificationkit/iconshortcuts/a", "in/swiggy/android/notificationkit/iconshortcuts/b", "notification-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class IconShortcutsBuilder {

    @NotNull
    private static final String CHANNEL_ID = "marketing_notification_id";

    @NotNull
    private static final String CHANNEL_NAME = "Promotions";
    private static final int CONTAINER_REQUEST_CODE = 0;

    @NotNull
    public static final a Companion = new a();

    @NotNull
    private static final String DEFAULT_CONTAINER_URI = "swiggy://home";
    private static final int HTTP_TIMEOUT_MS = 5000;

    @NotNull
    private static final String KEY_ACTION_VALUE_PREFIX = "action_value_";

    @NotNull
    private static final String KEY_IMAGE_URL_PREFIX = "image_url_";

    @NotNull
    private static final String KEY_ITEM_ID_PREFIX = "item_id_";

    @NotNull
    private static final String KEY_ITEM_LABEL_PREFIX = "item_label_";

    @NotNull
    private static final String KEY_PAYLOAD_JSON = "icon_shortcuts_payload";

    @NotNull
    public static final String KEY_SHORTCUT_ITEM_ID = "icon_shortcuts_item_id";

    @NotNull
    public static final String KEY_SHORTCUT_NOTIFICATION_ID = "icon_shortcuts_notification_id";

    @NotNull
    private static final String KEY_TEMPLATE_TYPE = "template_type";
    private static final int MAX_BITMAP_BYTES = 2097152;
    private static final int MAX_ICON_COUNT = 6;
    private static final int MAX_ICON_PX = 144;
    public static final int NOTIFICATION_ID = 5005;
    private static final int STREAM_BUFFER_SIZE = 8192;

    @NotNull
    private static final String TAG = "IconShortcutsBuilder";

    @NotNull
    public static final String TEMPLATE_TYPE = "icon_shortcuts_style";

    @NotNull
    private final Context context;

    @NotNull
    private final in.swiggy.android.notificationkit.interfaces.a deeplinkIntentProvider;

    @NotNull
    private final dagger.a eventHandler;

    @NotNull
    private final d0 scope;

    /* JADX INFO: renamed from: in.swiggy.android.notificationkit.iconshortcuts.IconShortcutsBuilder$buildAndShow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    @c(c = "in.swiggy.android.notificationkit.iconshortcuts.IconShortcutsBuilder$buildAndShow$1", f = "IconShortcutsBuilder.kt", l = {99}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60348a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Bundle f60349c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Bundle bundle, d dVar) {
            super(2, dVar);
            this.f60349c = bundle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return IconShortcutsBuilder.this.new AnonymousClass1(this.f60349c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IconShortcutsBuilder iconShortcutsBuilder = IconShortcutsBuilder.this;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f60348a;
            try {
                if (i2 == 0) {
                    l.b(obj);
                    Bundle bundleNormalizePayload$notification_kit = iconShortcutsBuilder.normalizePayload$notification_kit(this.f60349c);
                    this.f60348a = 1;
                    if (iconShortcutsBuilder.buildAndShowInternal(bundleNormalizePayload$notification_kit, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
            } catch (Exception e2) {
                w.l(IconShortcutsBuilder.TAG, e2);
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.notificationkit.iconshortcuts.IconShortcutsBuilder$buildAndShowInternal$1, reason: invalid class name and case insensitive filesystem */
    @c(c = "in.swiggy.android.notificationkit.iconshortcuts.IconShortcutsBuilder", f = "IconShortcutsBuilder.kt", l = {189}, m = "buildAndShowInternal", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class C02321 extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Bundle f60350a;
        public String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f60351c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RemoteViews f60352d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public RemoteViews f60353e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int[] f60354f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int[] f60355g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int[] f60356h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public ArrayList f60357i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public /* synthetic */ Object f60358j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f60360l;

        public C02321(d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f60358j = obj;
            this.f60360l |= Integer.MIN_VALUE;
            return IconShortcutsBuilder.this.buildAndShowInternal(null, this);
        }
    }

    public IconShortcutsBuilder(@NotNull Context context, @NotNull in.swiggy.android.notificationkit.interfaces.a aVar, @NotNull dagger.a aVar2) {
        context.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.context = context;
        this.deeplinkIntentProvider = aVar;
        this.eventHandler = aVar2;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.scope = n.a(kotlinx.coroutines.scheduling.d.f88225a.plus(n.d()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object buildAndShowInternal(Bundle bundle, d<? super Unit> dVar) throws Throwable {
        C02321 c02321;
        String str;
        String str2;
        RemoteViews remoteViews;
        RemoteViews remoteViews2;
        int[] iArr;
        int i2;
        int[] iArr2;
        Bundle bundle2;
        ArrayList arrayList;
        int[] iArr3;
        String str3;
        if (dVar instanceof C02321) {
            c02321 = (C02321) dVar;
            int i3 = c02321.f60360l;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c02321.f60360l = i3 - Integer.MIN_VALUE;
            } else {
                c02321 = new C02321(dVar);
            }
        } else {
            c02321 = new C02321(dVar);
        }
        Object obj = c02321.f60358j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = c02321.f60360l;
        if (i4 == 0) {
            l.b(obj);
            if (!new a1(this.context).b.areNotificationsEnabled()) {
                return Unit.f87273a;
            }
            String string = bundle.getString(EntityTileTextContainer.TITLE);
            String str4 = "";
            str = string == null ? "" : string;
            String string2 = bundle.getString(Constants.SessionReplay.OFFLINE_KEY_BODY);
            str2 = string2 == null ? "" : string2;
            String str5 = Build.MANUFACTURER;
            str5.getClass();
            Locale locale = Locale.ROOT;
            locale.getClass();
            String lowerCase = str5.toLowerCase(locale);
            lowerCase.getClass();
            boolean zEquals = lowerCase.equals("vivo");
            int i5 = zEquals ? in.swiggy.android.notificationkit.e.icon_shortcuts_collapsed_small_layout_decorated_style : in.swiggy.android.notificationkit.e.icon_shortcuts_collapsed_layout_decorated_style;
            int i6 = zEquals ? in.swiggy.android.notificationkit.e.icon_shortcuts_expanded_small_layout_decorated_style : in.swiggy.android.notificationkit.e.icon_shortcuts_expanded_layout_decorated_style;
            remoteViews = new RemoteViews(this.context.getPackageName(), i5);
            remoteViews2 = new RemoteViews(this.context.getPackageName(), i6);
            iArr = new int[]{in.swiggy.android.notificationkit.d.icon_shortcuts_image_1, in.swiggy.android.notificationkit.d.icon_shortcuts_image_2, in.swiggy.android.notificationkit.d.icon_shortcuts_image_3, in.swiggy.android.notificationkit.d.icon_shortcuts_image_4, in.swiggy.android.notificationkit.d.icon_shortcuts_image_5, in.swiggy.android.notificationkit.d.icon_shortcuts_image_6};
            int[] iArr4 = {in.swiggy.android.notificationkit.d.icon_shortcuts_label_1, in.swiggy.android.notificationkit.d.icon_shortcuts_label_2, in.swiggy.android.notificationkit.d.icon_shortcuts_label_3, in.swiggy.android.notificationkit.d.icon_shortcuts_label_4, in.swiggy.android.notificationkit.d.icon_shortcuts_label_5, in.swiggy.android.notificationkit.d.icon_shortcuts_label_6};
            i2 = 0;
            int[] iArr5 = {in.swiggy.android.notificationkit.d.icon_shortcuts_slot_1, in.swiggy.android.notificationkit.d.icon_shortcuts_slot_2, in.swiggy.android.notificationkit.d.icon_shortcuts_slot_3, in.swiggy.android.notificationkit.d.icon_shortcuts_slot_4, in.swiggy.android.notificationkit.d.icon_shortcuts_slot_5, in.swiggy.android.notificationkit.d.icon_shortcuts_slot_6};
            IntRange intRange = new IntRange(1, 6, 1);
            ArrayList arrayList2 = new ArrayList(b0.q(intRange, 10));
            Iterator it = intRange.iterator();
            while (((j) it).f87490c) {
                int iNextInt = ((k0) it).nextInt();
                String str6 = str4;
                Iterator it2 = it;
                String string3 = bundle.getString(KEY_ITEM_ID_PREFIX + iNextInt);
                CoroutineSingletons coroutineSingletons2 = coroutineSingletons;
                String string4 = bundle.getString(KEY_IMAGE_URL_PREFIX + iNextInt);
                int[] iArr6 = iArr5;
                String string5 = bundle.getString(KEY_ACTION_VALUE_PREFIX + iNextInt);
                if (string5 == null) {
                    string5 = str6;
                }
                arrayList2.add(new b(string3, string4, string5, bundle.getString(KEY_ITEM_LABEL_PREFIX + iNextInt)));
                str4 = str6;
                it = it2;
                coroutineSingletons = coroutineSingletons2;
                iArr5 = iArr6;
                iArr4 = iArr4;
            }
            CoroutineSingletons coroutineSingletons3 = coroutineSingletons;
            int[] iArr7 = iArr5;
            IconShortcutsBuilder$buildAndShowInternal$bitmaps$1 iconShortcutsBuilder$buildAndShowInternal$bitmaps$1 = new IconShortcutsBuilder$buildAndShowInternal$bitmaps$1(arrayList2, this, null);
            c02321.f60350a = bundle;
            c02321.b = str;
            c02321.f60351c = str2;
            c02321.f60352d = remoteViews;
            c02321.f60353e = remoteViews2;
            c02321.f60354f = iArr;
            iArr2 = iArr4;
            c02321.f60355g = iArr2;
            c02321.f60356h = iArr7;
            c02321.f60357i = arrayList2;
            c02321.f60360l = 1;
            Object objK = n.k(iconShortcutsBuilder$buildAndShowInternal$bitmaps$1, c02321);
            if (objK == coroutineSingletons3) {
                return coroutineSingletons3;
            }
            bundle2 = bundle;
            arrayList = arrayList2;
            obj = objK;
            iArr3 = iArr7;
        } else {
            if (i4 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList = c02321.f60357i;
            iArr3 = c02321.f60356h;
            iArr2 = c02321.f60355g;
            iArr = c02321.f60354f;
            remoteViews2 = c02321.f60353e;
            remoteViews = c02321.f60352d;
            str2 = c02321.f60351c;
            str = c02321.b;
            bundle2 = c02321.f60350a;
            l.b(obj);
            i2 = 0;
        }
        List list = (List) obj;
        Iterator it3 = arrayList.iterator();
        int i7 = i2;
        while (it3.hasNext()) {
            Object next = it3.next();
            int i8 = i7 + 1;
            if (i7 < 0) {
                a0.p();
                throw null;
            }
            b bVar = (b) next;
            String str7 = bVar.f60365a;
            String str8 = bVar.f60367d;
            if (str7 == null || str7.length() == 0 || (str3 = bVar.b) == null || str3.length() == 0) {
                remoteViews.setViewVisibility(iArr3[i7], 8);
                remoteViews2.setViewVisibility(iArr3[i7], 8);
            } else {
                Bitmap bitmap = (Bitmap) list.get(i7);
                if (bitmap != null) {
                    remoteViews.setImageViewBitmap(iArr[i7], bitmap);
                    remoteViews2.setImageViewBitmap(iArr[i7], bitmap);
                }
                if (str8 != null && str8.length() != 0) {
                    remoteViews2.setTextViewText(iArr2[i7], str8);
                }
                PendingIntent pendingIntentBuildIconClickPendingIntent = buildIconClickPendingIntent(bundle2, bVar.f60365a, bVar.f60366c, i8);
                remoteViews.setOnClickPendingIntent(iArr3[i7], pendingIntentBuildIconClickPendingIntent);
                remoteViews2.setOnClickPendingIntent(iArr3[i7], pendingIntentBuildIconClickPendingIntent);
            }
            it3 = it3;
            i7 = i8;
        }
        Context context = this.context;
        Object obj2 = this.eventHandler.get();
        obj2.getClass();
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) obj2;
        context.getClass();
        bundle2.getClass();
        try {
            JSONObject jSONObjectD = g.D(context);
            jSONObjectD.put("notification_source", "icon_shortcuts");
            g.v(jSONObjectD, bundle2);
            g.W(aVar, "push_notification_seen", jSONObjectD);
        } catch (Exception e2) {
            w.l("PnAnalyticsEventUtils", e2);
        }
        ensureChannelExists();
        z zVar = new z(this.context, CHANNEL_ID);
        zVar.C.icon = in.swiggy.android.notificationkit.c.swiggy_notification_white;
        zVar.f9692e = z.d(str);
        zVar.f9693f = z.d(str2);
        zVar.p(new g0());
        zVar.x = remoteViews;
        zVar.y = remoteViews2;
        zVar.f9694g = buildContainerClickPendingIntent(bundle2);
        zVar.j(16, true);
        Notification notificationB = zVar.b();
        notificationB.getClass();
        new a1(this.context).a(NOTIFICATION_ID, notificationB);
        return Unit.f87273a;
    }

    private final PendingIntent buildContainerClickPendingIntent(Bundle payload) {
        in.swiggy.android.notificationkit.interfaces.a aVar = this.deeplinkIntentProvider;
        Context context = this.context;
        ((in.swiggy.android.utils.c) aVar).getClass();
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) DeepLinkActivity.class);
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(DEFAULT_CONTAINER_URI));
        intent.putExtra("landing_activity", DEFAULT_CONTAINER_URI);
        intent.putExtra(KEY_SHORTCUT_NOTIFICATION_ID, NOTIFICATION_ID);
        putAnalyticsExtras(intent, payload);
        intent.setFlags(872415232);
        PendingIntent activity = PendingIntent.getActivity(this.context, 0, intent, Build.VERSION.SDK_INT >= 31 ? 201326592 : 134217728);
        activity.getClass();
        return activity;
    }

    private final PendingIntent buildIconClickPendingIntent(Bundle payload, String itemId, String actionValue, int requestCode) {
        in.swiggy.android.notificationkit.interfaces.a aVar = this.deeplinkIntentProvider;
        Context context = this.context;
        ((in.swiggy.android.utils.c) aVar).getClass();
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) DeepLinkActivity.class);
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(actionValue));
        intent.putExtra("landing_activity", actionValue);
        intent.putExtra(KEY_SHORTCUT_ITEM_ID, itemId);
        intent.putExtra(KEY_SHORTCUT_NOTIFICATION_ID, NOTIFICATION_ID);
        putAnalyticsExtras(intent, payload);
        intent.setFlags(872415232);
        PendingIntent activity = PendingIntent.getActivity(this.context, requestCode, intent, Build.VERSION.SDK_INT >= 31 ? 201326592 : 134217728);
        activity.getClass();
        return activity;
    }

    private final Bitmap decodeSampledBitmap(byte[] bytes) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactoryInstrumentation.decodeByteArray(bytes, 0, bytes.length, options);
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = computeInSampleSize$notification_kit(options.outWidth, options.outHeight);
        return BitmapFactoryInstrumentation.decodeByteArray(bytes, 0, bytes.length, options2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r0v2 */
    public final Bitmap downloadBitmap(String url) throws Throwable {
        HttpURLConnection httpURLConnection;
        ?? r0 = 0;
        try {
            try {
                URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(new URL(url).openConnection());
                uRLConnectionOpenConnection.getClass();
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                httpURLConnection.setDoInput(true);
                try {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        inputStream.getClass();
                        byte[] boundedBytes = readBoundedBytes(inputStream, MAX_BITMAP_BYTES);
                        com.facebook.appevents.c.j(inputStream, null);
                        if (boundedBytes == null) {
                            httpURLConnection.disconnect();
                            return null;
                        }
                        Bitmap bitmapDecodeSampledBitmap = decodeSampledBitmap(boundedBytes);
                        httpURLConnection.disconnect();
                        return bitmapDecodeSampledBitmap;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            com.facebook.appevents.c.j(inputStream, th);
                            throw th2;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    w.l(TAG, e);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                r0 = url;
                if (r0 != 0) {
                    r0.disconnect();
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            httpURLConnection = null;
        } catch (Throwable th4) {
            th = th4;
            if (r0 != 0) {
                r0.disconnect();
            }
            throw th;
        }
    }

    private final void ensureChannelExists() {
        NotificationManager notificationManager;
        if (Build.VERSION.SDK_INT < 26 || (notificationManager = (NotificationManager) this.context.getSystemService(NotificationManager.class)) == null || notificationManager.getNotificationChannel(CHANNEL_ID) != null) {
            return;
        }
        notificationManager.createNotificationChannel(new NotificationChannel(CHANNEL_ID, CHANNEL_NAME, 3));
    }

    private final void putAnalyticsExtras(Intent intent, Bundle payload) {
        Set<String> setKeySet = payload.keySet();
        if (setKeySet != null) {
            for (String str : setKeySet) {
                String string = payload.getString(str);
                if (string != null) {
                    intent.putExtra(str, string);
                }
            }
        }
        String string2 = payload.getString("gcm_campaign_id");
        if (string2 != null) {
            intent.putExtra("gcm_campaign_id", string2);
        }
        String string3 = payload.getString("moe_cid_attr");
        if (string3 != null) {
            intent.putExtra("moe_cid_attr", string3);
        }
        String strW = g.w(payload.getString("moe_cid_attr"));
        if (strW != null) {
            intent.putExtra("campaign_name", strW);
        }
    }

    private final byte[] readBoundedBytes(InputStream inputStream, int i2) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        int i3 = 0;
        while (true) {
            int i4 = inputStream.read(bArr);
            if (i4 < 0) {
                return byteArrayOutputStream.toByteArray();
            }
            i3 += i4;
            if (i3 > i2) {
                return null;
            }
            byteArrayOutputStream.write(bArr, 0, i4);
        }
    }

    public final void buildAndShow(@NotNull Bundle payload) {
        payload.getClass();
        n.w(this.scope, null, null, new AnonymousClass1(payload, null), 3);
    }

    public final int computeInSampleSize$notification_kit(int width, int height) {
        int i2 = 1;
        if (width > 0 && height > 0) {
            int i3 = width / 2;
            int i4 = height / 2;
            while (i3 / i2 >= MAX_ICON_PX && i4 / i2 >= MAX_ICON_PX) {
                i2 *= 2;
            }
        }
        return i2;
    }

    public final boolean isForThisTemplate(@NotNull Bundle payload) {
        payload.getClass();
        String string = payload.getString(KEY_TEMPLATE_TYPE);
        if (string != null) {
            return string.equals(TEMPLATE_TYPE);
        }
        String string2 = payload.getString(KEY_PAYLOAD_JSON);
        if (string2 == null) {
            return false;
        }
        try {
            return Intrinsics.e(new JSONObject(string2).optString(KEY_TEMPLATE_TYPE), TEMPLATE_TYPE);
        } catch (Exception e2) {
            w.l(TAG, e2);
            return false;
        }
    }

    @NotNull
    public final Bundle normalizePayload$notification_kit(@NotNull Bundle payload) {
        payload.getClass();
        String string = payload.getString(KEY_PAYLOAD_JSON);
        if (string == null) {
            return payload;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            Bundle bundle = new Bundle(payload);
            bundle.remove(KEY_PAYLOAD_JSON);
            Iterator<String> itKeys = jSONObject.keys();
            itKeys.getClass();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!bundle.containsKey(next)) {
                    bundle.putString(next, jSONObject.optString(next));
                }
            }
            return bundle;
        } catch (Exception e2) {
            w.l(TAG, e2);
            return payload;
        }
    }
}
