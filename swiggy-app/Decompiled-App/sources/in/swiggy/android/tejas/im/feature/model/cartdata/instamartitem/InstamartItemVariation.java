package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import androidx.appcompat.widget.a1;
import com.appsflyer.internal.k;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.instamart_base.product.MediaItem;
import in.swiggy.android.instamart_base.product.MediaItem$$serializer;
import in.swiggy.android.tejas.im.feature.listing.model.a;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.SkuSlotInfo;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.SkuSlotInfo$$serializer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\bW\b\u0087\b\u0018\u0000 Ê\u00012\u00020\u0001:\u0004Ë\u0001Ê\u0001BÕ\u0003\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010$\u0012\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010\t\u0012\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010$\u0012\u0010\b\u0002\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\t¢\u0006\u0004\b3\u00104B«\u0003\b\u0010\u0012\u0006\u00105\u001a\u00020\u0019\u0012\u0006\u00106\u001a\u00020\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0002\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\u0010%\u001a\u0004\u0018\u00010$\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u0012\b\u0010)\u001a\u0004\u0018\u00010$\u0012\b\u0010*\u001a\u0004\u0018\u00010$\u0012\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010\t\u0012\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u0012\b\u0010/\u001a\u0004\u0018\u00010.\u0012\b\u00100\u001a\u0004\u0018\u00010$\u0012\u000e\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\t\u0012\b\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b3\u00109J\u0012\u0010:\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0012\u0010<\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b<\u0010;J\u0012\u0010=\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b=\u0010;J\u0012\u0010>\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b>\u0010;J\u0012\u0010?\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b?\u0010;J\u0012\u0010@\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b@\u0010;J\u0018\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bA\u0010BJ\u0018\u0010C\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bC\u0010BJ\u0012\u0010D\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bD\u0010EJ\u0012\u0010F\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bF\u0010;J\u0012\u0010G\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bG\u0010;J\u0012\u0010H\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bH\u0010;J\u0012\u0010I\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\bI\u0010JJ\u0018\u0010K\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bK\u0010BJ\u0012\u0010L\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\bL\u0010MJ\u0012\u0010N\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\bN\u0010OJ\u0012\u0010P\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\bP\u0010QJ\u0012\u0010R\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\bR\u0010QJ\u0012\u0010S\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\bS\u0010QJ\u0012\u0010T\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bT\u0010;J\u0012\u0010U\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0004\bU\u0010VJ\u0012\u0010W\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bW\u0010;J\u0012\u0010X\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bX\u0010;J\u0012\u0010Y\u001a\u0004\u0018\u00010\"HÆ\u0003¢\u0006\u0004\bY\u0010ZJ\u0012\u0010[\u001a\u0004\u0018\u00010$HÆ\u0003¢\u0006\u0004\b[\u0010\\J\u0012\u0010]\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b]\u0010;J\u0012\u0010^\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b^\u0010;J\u0018\u0010_\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b_\u0010BJ\u0012\u0010`\u001a\u0004\u0018\u00010$HÆ\u0003¢\u0006\u0004\b`\u0010\\J\u0012\u0010a\u001a\u0004\u0018\u00010$HÆ\u0003¢\u0006\u0004\ba\u0010\\J\u0018\u0010b\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bb\u0010BJ\u0018\u0010c\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bc\u0010BJ\u0012\u0010d\u001a\u0004\u0018\u00010.HÆ\u0003¢\u0006\u0004\bd\u0010eJ\u0012\u0010f\u001a\u0004\u0018\u00010$HÆ\u0003¢\u0006\u0004\bf\u0010\\J\u0018\u0010g\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bg\u0010BJÞ\u0003\u0010h\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010$2\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010\t2\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\n\b\u0002\u00100\u001a\u0004\u0018\u00010$2\u0010\b\u0002\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\tHÆ\u0001¢\u0006\u0004\bh\u0010iJ\u0010\u0010j\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bj\u0010;J\u0010\u0010k\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\bk\u0010lJ\u001a\u0010n\u001a\u00020$2\b\u0010m\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bn\u0010oJ'\u0010x\u001a\u00020u2\u0006\u0010p\u001a\u00020\u00002\u0006\u0010r\u001a\u00020q2\u0006\u0010t\u001a\u00020sH\u0001¢\u0006\u0004\bv\u0010wR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010y\u0012\u0004\b{\u0010|\u001a\u0004\bz\u0010;R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010y\u0012\u0004\b~\u0010|\u001a\u0004\b}\u0010;R#\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0013\n\u0004\b\u0005\u0010y\u0012\u0005\b\u0080\u0001\u0010|\u001a\u0004\b\u007f\u0010;R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b\u0006\u0010y\u0012\u0005\b\u0082\u0001\u0010|\u001a\u0005\b\u0081\u0001\u0010;R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b\u0007\u0010y\u0012\u0005\b\u0084\u0001\u0010|\u001a\u0005\b\u0083\u0001\u0010;R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b\b\u0010y\u0012\u0005\b\u0086\u0001\u0010|\u001a\u0005\b\u0085\u0001\u0010;R+\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\n\u0010\u0087\u0001\u0012\u0005\b\u0089\u0001\u0010|\u001a\u0005\b\u0088\u0001\u0010BR+\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\f\u0010\u0087\u0001\u0012\u0005\b\u008b\u0001\u0010|\u001a\u0005\b\u008a\u0001\u0010BR%\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u000e\u0010\u008c\u0001\u0012\u0005\b\u008e\u0001\u0010|\u001a\u0005\b\u008d\u0001\u0010ER$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b\u000f\u0010y\u0012\u0005\b\u0090\u0001\u0010|\u001a\u0005\b\u008f\u0001\u0010;R$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b\u0010\u0010y\u0012\u0005\b\u0092\u0001\u0010|\u001a\u0005\b\u0091\u0001\u0010;R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b\u0011\u0010y\u0012\u0005\b\u0094\u0001\u0010|\u001a\u0005\b\u0093\u0001\u0010;R%\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0013\u0010\u0095\u0001\u0012\u0005\b\u0097\u0001\u0010|\u001a\u0005\b\u0096\u0001\u0010JR+\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0014\u0010\u0087\u0001\u0012\u0005\b\u0099\u0001\u0010|\u001a\u0005\b\u0098\u0001\u0010BR%\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0016\u0010\u009a\u0001\u0012\u0005\b\u009c\u0001\u0010|\u001a\u0005\b\u009b\u0001\u0010MR%\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0018\u0010\u009d\u0001\u0012\u0005\b\u009f\u0001\u0010|\u001a\u0005\b\u009e\u0001\u0010OR%\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u001a\u0010 \u0001\u0012\u0005\b¢\u0001\u0010|\u001a\u0005\b¡\u0001\u0010QR%\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u001b\u0010 \u0001\u0012\u0005\b¤\u0001\u0010|\u001a\u0005\b£\u0001\u0010QR%\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u001c\u0010 \u0001\u0012\u0005\b¦\u0001\u0010|\u001a\u0005\b¥\u0001\u0010QR$\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b\u001d\u0010y\u0012\u0005\b¨\u0001\u0010|\u001a\u0005\b§\u0001\u0010;R%\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u001f\u0010©\u0001\u0012\u0005\b«\u0001\u0010|\u001a\u0005\bª\u0001\u0010VR$\u0010 \u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b \u0010y\u0012\u0005\b\u00ad\u0001\u0010|\u001a\u0005\b¬\u0001\u0010;R$\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b!\u0010y\u0012\u0005\b¯\u0001\u0010|\u001a\u0005\b®\u0001\u0010;R%\u0010#\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b#\u0010°\u0001\u0012\u0005\b²\u0001\u0010|\u001a\u0005\b±\u0001\u0010ZR%\u0010%\u001a\u0004\u0018\u00010$8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b%\u0010³\u0001\u0012\u0005\bµ\u0001\u0010|\u001a\u0005\b´\u0001\u0010\\R$\u0010&\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b&\u0010y\u0012\u0005\b·\u0001\u0010|\u001a\u0005\b¶\u0001\u0010;R$\u0010'\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b'\u0010y\u0012\u0005\b¹\u0001\u0010|\u001a\u0005\b¸\u0001\u0010;R+\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b(\u0010\u0087\u0001\u0012\u0005\b»\u0001\u0010|\u001a\u0005\bº\u0001\u0010BR$\u0010)\u001a\u0004\u0018\u00010$8\u0006X\u0087\u0004¢\u0006\u0014\n\u0005\b)\u0010³\u0001\u0012\u0005\b¼\u0001\u0010|\u001a\u0004\b)\u0010\\R%\u0010*\u001a\u0004\u0018\u00010$8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b*\u0010³\u0001\u0012\u0005\b¾\u0001\u0010|\u001a\u0005\b½\u0001\u0010\\R+\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b,\u0010\u0087\u0001\u0012\u0005\bÀ\u0001\u0010|\u001a\u0005\b¿\u0001\u0010BR+\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b-\u0010\u0087\u0001\u0012\u0005\bÂ\u0001\u0010|\u001a\u0005\bÁ\u0001\u0010BR%\u0010/\u001a\u0004\u0018\u00010.8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b/\u0010Ã\u0001\u0012\u0005\bÅ\u0001\u0010|\u001a\u0005\bÄ\u0001\u0010eR%\u00100\u001a\u0004\u0018\u00010$8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b0\u0010³\u0001\u0012\u0005\bÇ\u0001\u0010|\u001a\u0005\bÆ\u0001\u0010\\R+\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b2\u0010\u0087\u0001\u0012\u0005\bÉ\u0001\u0010|\u001a\u0005\bÈ\u0001\u0010B¨\u0006Ì\u0001"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemVariation;", "", "", "id", "taxCode", "commissionCode", "hsnCode", "displayName", "spin", "", "images", "Lin/swiggy/android/instamart_base/product/MediaItem;", "mediaItems", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemPrice;", "price", FirebaseAnalytics.Param.DISCOUNT, "quantity", "metaForPd", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMeta;", "meta", "tags", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemInventory;", "inventory", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCartAllowedQty;", "cartAllowedQuantity", "", "maxAllowedQuantity", "weightInGrams", "subCategoryTypeMaxAllowedQuantity", "subCategoryType", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemDimension;", "dimensions", "category", "superCategory", "Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/SkuSlotInfo;", "skuSlotInfo", "", "default", "quantityDescription", "secondaryQuantityDescription", "couponLessOffers", "isRxRequired", "externalPharmacyItem", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartVariationTags;", "variationTags", "attributeTags", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes;", "printAttributes", "printItem", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCustomisationDetails;", "customisationDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemPrice;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMeta;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemInventory;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCartAllowedQty;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemDimension;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/SkuSlotInfo;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes;Ljava/lang/Boolean;Ljava/util/List;)V", "seen0", "seen1", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemPrice;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMeta;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemInventory;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCartAllowedQty;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemDimension;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/SkuSlotInfo;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes;Ljava/lang/Boolean;Ljava/util/List;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Ljava/util/List;", "component8", "component9", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemPrice;", "component10", "component11", "component12", "component13", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMeta;", "component14", "component15", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemInventory;", "component16", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCartAllowedQty;", "component17", "()Ljava/lang/Integer;", "component18", "component19", "component20", "component21", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemDimension;", "component22", "component23", "component24", "()Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/SkuSlotInfo;", "component25", "()Ljava/lang/Boolean;", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes;", "component34", "component35", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemPrice;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMeta;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemInventory;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCartAllowedQty;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemDimension;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/SkuSlotInfo;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes;Ljava/lang/Boolean;Ljava/util/List;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemVariation;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemVariation;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getId", "getId$annotations", "()V", "getTaxCode", "getTaxCode$annotations", "getCommissionCode", "getCommissionCode$annotations", "getHsnCode", "getHsnCode$annotations", "getDisplayName", "getDisplayName$annotations", "getSpin", "getSpin$annotations", "Ljava/util/List;", "getImages", "getImages$annotations", "getMediaItems", "getMediaItems$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemPrice;", "getPrice", "getPrice$annotations", "getDiscount", "getDiscount$annotations", "getQuantity", "getQuantity$annotations", "getMetaForPd", "getMetaForPd$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMeta;", "getMeta", "getMeta$annotations", "getTags", "getTags$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemInventory;", "getInventory", "getInventory$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCartAllowedQty;", "getCartAllowedQuantity", "getCartAllowedQuantity$annotations", "Ljava/lang/Integer;", "getMaxAllowedQuantity", "getMaxAllowedQuantity$annotations", "getWeightInGrams", "getWeightInGrams$annotations", "getSubCategoryTypeMaxAllowedQuantity", "getSubCategoryTypeMaxAllowedQuantity$annotations", "getSubCategoryType", "getSubCategoryType$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemDimension;", "getDimensions", "getDimensions$annotations", "getCategory", "getCategory$annotations", "getSuperCategory", "getSuperCategory$annotations", "Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/SkuSlotInfo;", "getSkuSlotInfo", "getSkuSlotInfo$annotations", "Ljava/lang/Boolean;", "getDefault", "getDefault$annotations", "getQuantityDescription", "getQuantityDescription$annotations", "getSecondaryQuantityDescription", "getSecondaryQuantityDescription$annotations", "getCouponLessOffers", "getCouponLessOffers$annotations", "isRxRequired$annotations", "getExternalPharmacyItem", "getExternalPharmacyItem$annotations", "getVariationTags", "getVariationTags$annotations", "getAttributeTags", "getAttributeTags$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes;", "getPrintAttributes", "getPrintAttributes$annotations", "getPrintItem", "getPrintItem$annotations", "getCustomisationDetails", "getCustomisationDetails$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class InstamartItemVariation {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("attribute_tags")
    private final List<String> attributeTags;

    @SerializedName("cart_allowed_quantity")
    private final InstamartItemCartAllowedQty cartAllowedQuantity;

    @SerializedName("category")
    private final String category;

    @SerializedName("commission_code")
    private final String commissionCode;

    @SerializedName("coupon_less_offers")
    private final List<String> couponLessOffers;

    @SerializedName("customisation_details")
    private final List<InstamartItemCustomisationDetails> customisationDetails;

    @SerializedName("default")
    private final Boolean default;

    @SerializedName("dimensions")
    private final InstamartItemDimension dimensions;

    @SerializedName(FirebaseAnalytics.Param.DISCOUNT)
    private final String discount;

    @SerializedName("display_name")
    private final String displayName;

    @SerializedName("external_pharmacy_item")
    private final Boolean externalPharmacyItem;

    @SerializedName("hsn_code")
    private final String hsnCode;

    @SerializedName("id")
    private final String id;

    @SerializedName("images")
    private final List<String> images;

    @SerializedName("inventory")
    private final InstamartItemInventory inventory;

    @SerializedName("rx_required")
    private final Boolean isRxRequired;

    @SerializedName("max_allowed_quantity")
    private final Integer maxAllowedQuantity;

    @SerializedName("mediasList")
    private final List<MediaItem> mediaItems;

    @SerializedName("meta")
    private final InstamartItemMeta meta;

    @SerializedName("meta_for_pd")
    private final String metaForPd;

    @SerializedName("price")
    private final InstamartItemPrice price;

    @SerializedName("print_attributes")
    private final InstamartPrintAttributes printAttributes;

    @SerializedName("print_item")
    private final Boolean printItem;

    @SerializedName("quantity")
    private final String quantity;

    @SerializedName("sku_quantity_with_combo")
    private final String quantityDescription;

    @SerializedName("sku_secondary_quantity")
    private final String secondaryQuantityDescription;

    @SerializedName("skuSlotInfo")
    private final SkuSlotInfo skuSlotInfo;

    @SerializedName("spin")
    private final String spin;

    @SerializedName("sub_category_type")
    private final String subCategoryType;

    @SerializedName("sub_category_type_max_allowed_quantity")
    private final Integer subCategoryTypeMaxAllowedQuantity;

    @SerializedName("super_category")
    private final String superCategory;

    @SerializedName("tags")
    private final List<String> tags;

    @SerializedName("tax_code")
    private final String taxCode;

    @SerializedName("variation_tags")
    private final List<InstamartVariationTags> variationTags;

    @SerializedName("weight_in_grams")
    private final Integer weightInGrams;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemVariation$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemVariation;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return InstamartItemVariation$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(21)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(22)), null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(23)), null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(24)), null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(25)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(26)), null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(27))};
    }

    public /* synthetic */ InstamartItemVariation(String str, String str2, String str3, String str4, String str5, String str6, List list, List list2, InstamartItemPrice instamartItemPrice, String str7, String str8, String str9, InstamartItemMeta instamartItemMeta, List list3, InstamartItemInventory instamartItemInventory, InstamartItemCartAllowedQty instamartItemCartAllowedQty, Integer num, Integer num2, Integer num3, String str10, InstamartItemDimension instamartItemDimension, String str11, String str12, SkuSlotInfo skuSlotInfo, Boolean bool, String str13, String str14, List list4, Boolean bool2, Boolean bool3, List list5, List list6, InstamartPrintAttributes instamartPrintAttributes, Boolean bool4, List list7, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : list, (i2 & 128) != 0 ? null : list2, (i2 & 256) != 0 ? null : instamartItemPrice, (i2 & 512) != 0 ? null : str7, (i2 & 1024) != 0 ? null : str8, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str9, (i2 & 4096) != 0 ? null : instamartItemMeta, (i2 & 8192) != 0 ? null : list3, (i2 & 16384) != 0 ? null : instamartItemInventory, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : instamartItemCartAllowedQty, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : num, (i2 & 131072) != 0 ? null : num2, (i2 & 262144) != 0 ? null : num3, (i2 & 524288) != 0 ? null : str10, (i2 & 1048576) != 0 ? null : instamartItemDimension, (i2 & 2097152) != 0 ? null : str11, (i2 & 4194304) != 0 ? null : str12, (i2 & 8388608) != 0 ? null : skuSlotInfo, (i2 & 16777216) != 0 ? null : bool, (i2 & 33554432) != 0 ? null : str13, (i2 & 67108864) != 0 ? null : str14, (i2 & 134217728) != 0 ? null : list4, (i2 & 268435456) != 0 ? null : bool2, (i2 & 536870912) != 0 ? null : bool3, (i2 & 1073741824) != 0 ? null : list5, (i2 & Integer.MIN_VALUE) != 0 ? null : list6, (i3 & 1) != 0 ? null : instamartPrintAttributes, (i3 & 2) != 0 ? null : bool4, (i3 & 4) != 0 ? null : list7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(z1.f88597a, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new e(MediaItem$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new e(z1.f88597a, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new e(z1.f88597a, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new e(InstamartVariationTags$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new e(z1.f88597a, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return new e(InstamartItemCustomisationDetails$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InstamartItemVariation copy$default(InstamartItemVariation instamartItemVariation, String str, String str2, String str3, String str4, String str5, String str6, List list, List list2, InstamartItemPrice instamartItemPrice, String str7, String str8, String str9, InstamartItemMeta instamartItemMeta, List list3, InstamartItemInventory instamartItemInventory, InstamartItemCartAllowedQty instamartItemCartAllowedQty, Integer num, Integer num2, Integer num3, String str10, InstamartItemDimension instamartItemDimension, String str11, String str12, SkuSlotInfo skuSlotInfo, Boolean bool, String str13, String str14, List list4, Boolean bool2, Boolean bool3, List list5, List list6, InstamartPrintAttributes instamartPrintAttributes, Boolean bool4, List list7, int i2, int i3, Object obj) {
        List list8;
        Boolean bool5;
        String str15 = (i2 & 1) != 0 ? instamartItemVariation.id : str;
        String str16 = (i2 & 2) != 0 ? instamartItemVariation.taxCode : str2;
        String str17 = (i2 & 4) != 0 ? instamartItemVariation.commissionCode : str3;
        String str18 = (i2 & 8) != 0 ? instamartItemVariation.hsnCode : str4;
        String str19 = (i2 & 16) != 0 ? instamartItemVariation.displayName : str5;
        String str20 = (i2 & 32) != 0 ? instamartItemVariation.spin : str6;
        List list9 = (i2 & 64) != 0 ? instamartItemVariation.images : list;
        List list10 = (i2 & 128) != 0 ? instamartItemVariation.mediaItems : list2;
        InstamartItemPrice instamartItemPrice2 = (i2 & 256) != 0 ? instamartItemVariation.price : instamartItemPrice;
        String str21 = (i2 & 512) != 0 ? instamartItemVariation.discount : str7;
        String str22 = (i2 & 1024) != 0 ? instamartItemVariation.quantity : str8;
        String str23 = (i2 & Barcode.FORMAT_PDF417) != 0 ? instamartItemVariation.metaForPd : str9;
        InstamartItemMeta instamartItemMeta2 = (i2 & 4096) != 0 ? instamartItemVariation.meta : instamartItemMeta;
        List list11 = (i2 & 8192) != 0 ? instamartItemVariation.tags : list3;
        String str24 = str15;
        InstamartItemInventory instamartItemInventory2 = (i2 & 16384) != 0 ? instamartItemVariation.inventory : instamartItemInventory;
        InstamartItemCartAllowedQty instamartItemCartAllowedQty2 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? instamartItemVariation.cartAllowedQuantity : instamartItemCartAllowedQty;
        Integer num4 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? instamartItemVariation.maxAllowedQuantity : num;
        Integer num5 = (i2 & 131072) != 0 ? instamartItemVariation.weightInGrams : num2;
        Integer num6 = (i2 & 262144) != 0 ? instamartItemVariation.subCategoryTypeMaxAllowedQuantity : num3;
        String str25 = (i2 & 524288) != 0 ? instamartItemVariation.subCategoryType : str10;
        InstamartItemDimension instamartItemDimension2 = (i2 & 1048576) != 0 ? instamartItemVariation.dimensions : instamartItemDimension;
        String str26 = (i2 & 2097152) != 0 ? instamartItemVariation.category : str11;
        String str27 = (i2 & 4194304) != 0 ? instamartItemVariation.superCategory : str12;
        SkuSlotInfo skuSlotInfo2 = (i2 & 8388608) != 0 ? instamartItemVariation.skuSlotInfo : skuSlotInfo;
        Boolean bool6 = (i2 & 16777216) != 0 ? instamartItemVariation.default : bool;
        String str28 = (i2 & 33554432) != 0 ? instamartItemVariation.quantityDescription : str13;
        String str29 = (i2 & 67108864) != 0 ? instamartItemVariation.secondaryQuantityDescription : str14;
        List list12 = (i2 & 134217728) != 0 ? instamartItemVariation.couponLessOffers : list4;
        Boolean bool7 = (i2 & 268435456) != 0 ? instamartItemVariation.isRxRequired : bool2;
        Boolean bool8 = (i2 & 536870912) != 0 ? instamartItemVariation.externalPharmacyItem : bool3;
        List list13 = (i2 & 1073741824) != 0 ? instamartItemVariation.variationTags : list5;
        List list14 = (i2 & Integer.MIN_VALUE) != 0 ? instamartItemVariation.attributeTags : list6;
        InstamartPrintAttributes instamartPrintAttributes2 = (i3 & 1) != 0 ? instamartItemVariation.printAttributes : instamartPrintAttributes;
        Boolean bool9 = (i3 & 2) != 0 ? instamartItemVariation.printItem : bool4;
        if ((i3 & 4) != 0) {
            bool5 = bool9;
            list8 = instamartItemVariation.customisationDetails;
        } else {
            list8 = list7;
            bool5 = bool9;
        }
        return instamartItemVariation.copy(str24, str16, str17, str18, str19, str20, list9, list10, instamartItemPrice2, str21, str22, str23, instamartItemMeta2, list11, instamartItemInventory2, instamartItemCartAllowedQty2, num4, num5, num6, str25, instamartItemDimension2, str26, str27, skuSlotInfo2, bool6, str28, str29, list12, bool7, bool8, list13, list14, instamartPrintAttributes2, bool5, list8);
    }

    public static /* synthetic */ void getAttributeTags$annotations() {
    }

    public static /* synthetic */ void getCartAllowedQuantity$annotations() {
    }

    public static /* synthetic */ void getCategory$annotations() {
    }

    public static /* synthetic */ void getCommissionCode$annotations() {
    }

    public static /* synthetic */ void getCouponLessOffers$annotations() {
    }

    public static /* synthetic */ void getCustomisationDetails$annotations() {
    }

    public static /* synthetic */ void getDefault$annotations() {
    }

    public static /* synthetic */ void getDimensions$annotations() {
    }

    public static /* synthetic */ void getDiscount$annotations() {
    }

    public static /* synthetic */ void getDisplayName$annotations() {
    }

    public static /* synthetic */ void getExternalPharmacyItem$annotations() {
    }

    public static /* synthetic */ void getHsnCode$annotations() {
    }

    public static /* synthetic */ void getId$annotations() {
    }

    public static /* synthetic */ void getImages$annotations() {
    }

    public static /* synthetic */ void getInventory$annotations() {
    }

    public static /* synthetic */ void getMaxAllowedQuantity$annotations() {
    }

    public static /* synthetic */ void getMediaItems$annotations() {
    }

    public static /* synthetic */ void getMeta$annotations() {
    }

    public static /* synthetic */ void getMetaForPd$annotations() {
    }

    public static /* synthetic */ void getPrice$annotations() {
    }

    public static /* synthetic */ void getPrintAttributes$annotations() {
    }

    public static /* synthetic */ void getPrintItem$annotations() {
    }

    public static /* synthetic */ void getQuantity$annotations() {
    }

    public static /* synthetic */ void getQuantityDescription$annotations() {
    }

    public static /* synthetic */ void getSecondaryQuantityDescription$annotations() {
    }

    public static /* synthetic */ void getSkuSlotInfo$annotations() {
    }

    public static /* synthetic */ void getSpin$annotations() {
    }

    public static /* synthetic */ void getSubCategoryType$annotations() {
    }

    public static /* synthetic */ void getSubCategoryTypeMaxAllowedQuantity$annotations() {
    }

    public static /* synthetic */ void getSuperCategory$annotations() {
    }

    public static /* synthetic */ void getTags$annotations() {
    }

    public static /* synthetic */ void getTaxCode$annotations() {
    }

    public static /* synthetic */ void getVariationTags$annotations() {
    }

    public static /* synthetic */ void getWeightInGrams$annotations() {
    }

    public static /* synthetic */ void isRxRequired$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(InstamartItemVariation self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (output.o(serialDesc) || self.id != null) {
            output.i(serialDesc, 0, z1.f88597a, self.id);
        }
        if (output.o(serialDesc) || self.taxCode != null) {
            output.i(serialDesc, 1, z1.f88597a, self.taxCode);
        }
        if (output.o(serialDesc) || self.commissionCode != null) {
            output.i(serialDesc, 2, z1.f88597a, self.commissionCode);
        }
        if (output.o(serialDesc) || self.hsnCode != null) {
            output.i(serialDesc, 3, z1.f88597a, self.hsnCode);
        }
        if (output.o(serialDesc) || self.displayName != null) {
            output.i(serialDesc, 4, z1.f88597a, self.displayName);
        }
        if (output.o(serialDesc) || self.spin != null) {
            output.i(serialDesc, 5, z1.f88597a, self.spin);
        }
        if (output.o(serialDesc) || self.images != null) {
            output.i(serialDesc, 6, lazyArr[6].getF87262a(), self.images);
        }
        if (output.o(serialDesc) || self.mediaItems != null) {
            output.i(serialDesc, 7, lazyArr[7].getF87262a(), self.mediaItems);
        }
        if (output.o(serialDesc) || self.price != null) {
            output.i(serialDesc, 8, InstamartItemPrice$$serializer.INSTANCE, self.price);
        }
        if (output.o(serialDesc) || self.discount != null) {
            output.i(serialDesc, 9, z1.f88597a, self.discount);
        }
        if (output.o(serialDesc) || self.quantity != null) {
            output.i(serialDesc, 10, z1.f88597a, self.quantity);
        }
        if (output.o(serialDesc) || self.metaForPd != null) {
            output.i(serialDesc, 11, z1.f88597a, self.metaForPd);
        }
        if (output.o(serialDesc) || self.meta != null) {
            output.i(serialDesc, 12, InstamartItemMeta$$serializer.INSTANCE, self.meta);
        }
        if (output.o(serialDesc) || self.tags != null) {
            output.i(serialDesc, 13, lazyArr[13].getF87262a(), self.tags);
        }
        if (output.o(serialDesc) || self.inventory != null) {
            output.i(serialDesc, 14, InstamartItemInventory$$serializer.INSTANCE, self.inventory);
        }
        if (output.o(serialDesc) || self.cartAllowedQuantity != null) {
            output.i(serialDesc, 15, InstamartItemCartAllowedQty$$serializer.INSTANCE, self.cartAllowedQuantity);
        }
        if (output.o(serialDesc) || self.maxAllowedQuantity != null) {
            output.i(serialDesc, 16, o0.f88561a, self.maxAllowedQuantity);
        }
        if (output.o(serialDesc) || self.weightInGrams != null) {
            output.i(serialDesc, 17, o0.f88561a, self.weightInGrams);
        }
        if (output.o(serialDesc) || self.subCategoryTypeMaxAllowedQuantity != null) {
            output.i(serialDesc, 18, o0.f88561a, self.subCategoryTypeMaxAllowedQuantity);
        }
        if (output.o(serialDesc) || self.subCategoryType != null) {
            output.i(serialDesc, 19, z1.f88597a, self.subCategoryType);
        }
        if (output.o(serialDesc) || self.dimensions != null) {
            output.i(serialDesc, 20, InstamartItemDimension$$serializer.INSTANCE, self.dimensions);
        }
        if (output.o(serialDesc) || self.category != null) {
            output.i(serialDesc, 21, z1.f88597a, self.category);
        }
        if (output.o(serialDesc) || self.superCategory != null) {
            output.i(serialDesc, 22, z1.f88597a, self.superCategory);
        }
        if (output.o(serialDesc) || self.skuSlotInfo != null) {
            output.i(serialDesc, 23, SkuSlotInfo$$serializer.INSTANCE, self.skuSlotInfo);
        }
        if (output.o(serialDesc) || self.default != null) {
            output.i(serialDesc, 24, h.f88527a, self.default);
        }
        if (output.o(serialDesc) || self.quantityDescription != null) {
            output.i(serialDesc, 25, z1.f88597a, self.quantityDescription);
        }
        if (output.o(serialDesc) || self.secondaryQuantityDescription != null) {
            output.i(serialDesc, 26, z1.f88597a, self.secondaryQuantityDescription);
        }
        if (output.o(serialDesc) || self.couponLessOffers != null) {
            output.i(serialDesc, 27, lazyArr[27].getF87262a(), self.couponLessOffers);
        }
        if (output.o(serialDesc) || self.isRxRequired != null) {
            output.i(serialDesc, 28, h.f88527a, self.isRxRequired);
        }
        if (output.o(serialDesc) || self.externalPharmacyItem != null) {
            output.i(serialDesc, 29, h.f88527a, self.externalPharmacyItem);
        }
        if (output.o(serialDesc) || self.variationTags != null) {
            output.i(serialDesc, 30, lazyArr[30].getF87262a(), self.variationTags);
        }
        if (output.o(serialDesc) || self.attributeTags != null) {
            output.i(serialDesc, 31, lazyArr[31].getF87262a(), self.attributeTags);
        }
        if (output.o(serialDesc) || self.printAttributes != null) {
            output.i(serialDesc, 32, InstamartPrintAttributes$$serializer.INSTANCE, self.printAttributes);
        }
        if (output.o(serialDesc) || self.printItem != null) {
            output.i(serialDesc, 33, h.f88527a, self.printItem);
        }
        if (!output.o(serialDesc) && self.customisationDetails == null) {
            return;
        }
        output.i(serialDesc, 34, lazyArr[34].getF87262a(), self.customisationDetails);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDiscount() {
        return this.discount;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getMetaForPd() {
        return this.metaForPd;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final InstamartItemMeta getMeta() {
        return this.meta;
    }

    public final List<String> component14() {
        return this.tags;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final InstamartItemInventory getInventory() {
        return this.inventory;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final InstamartItemCartAllowedQty getCartAllowedQuantity() {
        return this.cartAllowedQuantity;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getMaxAllowedQuantity() {
        return this.maxAllowedQuantity;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getWeightInGrams() {
        return this.weightInGrams;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Integer getSubCategoryTypeMaxAllowedQuantity() {
        return this.subCategoryTypeMaxAllowedQuantity;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTaxCode() {
        return this.taxCode;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getSubCategoryType() {
        return this.subCategoryType;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final InstamartItemDimension getDimensions() {
        return this.dimensions;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getSuperCategory() {
        return this.superCategory;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final SkuSlotInfo getSkuSlotInfo() {
        return this.skuSlotInfo;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Boolean getDefault() {
        return this.default;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getQuantityDescription() {
        return this.quantityDescription;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getSecondaryQuantityDescription() {
        return this.secondaryQuantityDescription;
    }

    public final List<String> component28() {
        return this.couponLessOffers;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Boolean getIsRxRequired() {
        return this.isRxRequired;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCommissionCode() {
        return this.commissionCode;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final Boolean getExternalPharmacyItem() {
        return this.externalPharmacyItem;
    }

    public final List<InstamartVariationTags> component31() {
        return this.variationTags;
    }

    public final List<String> component32() {
        return this.attributeTags;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final InstamartPrintAttributes getPrintAttributes() {
        return this.printAttributes;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final Boolean getPrintItem() {
        return this.printItem;
    }

    public final List<InstamartItemCustomisationDetails> component35() {
        return this.customisationDetails;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHsnCode() {
        return this.hsnCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSpin() {
        return this.spin;
    }

    public final List<String> component7() {
        return this.images;
    }

    public final List<MediaItem> component8() {
        return this.mediaItems;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final InstamartItemPrice getPrice() {
        return this.price;
    }

    @NotNull
    public final InstamartItemVariation copy(String id, String taxCode, String commissionCode, String hsnCode, String displayName, String spin, List<String> images, List<MediaItem> mediaItems, InstamartItemPrice price, String discount, String quantity, String metaForPd, InstamartItemMeta meta, List<String> tags, InstamartItemInventory inventory, InstamartItemCartAllowedQty cartAllowedQuantity, Integer maxAllowedQuantity, Integer weightInGrams, Integer subCategoryTypeMaxAllowedQuantity, String subCategoryType, InstamartItemDimension dimensions, String category, String superCategory, SkuSlotInfo skuSlotInfo, Boolean bool, String quantityDescription, String secondaryQuantityDescription, List<String> couponLessOffers, Boolean isRxRequired, Boolean externalPharmacyItem, List<InstamartVariationTags> variationTags, List<String> attributeTags, InstamartPrintAttributes printAttributes, Boolean printItem, List<InstamartItemCustomisationDetails> customisationDetails) {
        return new InstamartItemVariation(id, taxCode, commissionCode, hsnCode, displayName, spin, images, mediaItems, price, discount, quantity, metaForPd, meta, tags, inventory, cartAllowedQuantity, maxAllowedQuantity, weightInGrams, subCategoryTypeMaxAllowedQuantity, subCategoryType, dimensions, category, superCategory, skuSlotInfo, bool, quantityDescription, secondaryQuantityDescription, couponLessOffers, isRxRequired, externalPharmacyItem, variationTags, attributeTags, printAttributes, printItem, customisationDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstamartItemVariation)) {
            return false;
        }
        InstamartItemVariation instamartItemVariation = (InstamartItemVariation) other;
        return Intrinsics.e(this.id, instamartItemVariation.id) && Intrinsics.e(this.taxCode, instamartItemVariation.taxCode) && Intrinsics.e(this.commissionCode, instamartItemVariation.commissionCode) && Intrinsics.e(this.hsnCode, instamartItemVariation.hsnCode) && Intrinsics.e(this.displayName, instamartItemVariation.displayName) && Intrinsics.e(this.spin, instamartItemVariation.spin) && Intrinsics.e(this.images, instamartItemVariation.images) && Intrinsics.e(this.mediaItems, instamartItemVariation.mediaItems) && Intrinsics.e(this.price, instamartItemVariation.price) && Intrinsics.e(this.discount, instamartItemVariation.discount) && Intrinsics.e(this.quantity, instamartItemVariation.quantity) && Intrinsics.e(this.metaForPd, instamartItemVariation.metaForPd) && Intrinsics.e(this.meta, instamartItemVariation.meta) && Intrinsics.e(this.tags, instamartItemVariation.tags) && Intrinsics.e(this.inventory, instamartItemVariation.inventory) && Intrinsics.e(this.cartAllowedQuantity, instamartItemVariation.cartAllowedQuantity) && Intrinsics.e(this.maxAllowedQuantity, instamartItemVariation.maxAllowedQuantity) && Intrinsics.e(this.weightInGrams, instamartItemVariation.weightInGrams) && Intrinsics.e(this.subCategoryTypeMaxAllowedQuantity, instamartItemVariation.subCategoryTypeMaxAllowedQuantity) && Intrinsics.e(this.subCategoryType, instamartItemVariation.subCategoryType) && Intrinsics.e(this.dimensions, instamartItemVariation.dimensions) && Intrinsics.e(this.category, instamartItemVariation.category) && Intrinsics.e(this.superCategory, instamartItemVariation.superCategory) && Intrinsics.e(this.skuSlotInfo, instamartItemVariation.skuSlotInfo) && Intrinsics.e(this.default, instamartItemVariation.default) && Intrinsics.e(this.quantityDescription, instamartItemVariation.quantityDescription) && Intrinsics.e(this.secondaryQuantityDescription, instamartItemVariation.secondaryQuantityDescription) && Intrinsics.e(this.couponLessOffers, instamartItemVariation.couponLessOffers) && Intrinsics.e(this.isRxRequired, instamartItemVariation.isRxRequired) && Intrinsics.e(this.externalPharmacyItem, instamartItemVariation.externalPharmacyItem) && Intrinsics.e(this.variationTags, instamartItemVariation.variationTags) && Intrinsics.e(this.attributeTags, instamartItemVariation.attributeTags) && Intrinsics.e(this.printAttributes, instamartItemVariation.printAttributes) && Intrinsics.e(this.printItem, instamartItemVariation.printItem) && Intrinsics.e(this.customisationDetails, instamartItemVariation.customisationDetails);
    }

    public final List<String> getAttributeTags() {
        return this.attributeTags;
    }

    public final InstamartItemCartAllowedQty getCartAllowedQuantity() {
        return this.cartAllowedQuantity;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getCommissionCode() {
        return this.commissionCode;
    }

    public final List<String> getCouponLessOffers() {
        return this.couponLessOffers;
    }

    public final List<InstamartItemCustomisationDetails> getCustomisationDetails() {
        return this.customisationDetails;
    }

    public final Boolean getDefault() {
        return this.default;
    }

    public final InstamartItemDimension getDimensions() {
        return this.dimensions;
    }

    public final String getDiscount() {
        return this.discount;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final Boolean getExternalPharmacyItem() {
        return this.externalPharmacyItem;
    }

    public final String getHsnCode() {
        return this.hsnCode;
    }

    public final String getId() {
        return this.id;
    }

    public final List<String> getImages() {
        return this.images;
    }

    public final InstamartItemInventory getInventory() {
        return this.inventory;
    }

    public final Integer getMaxAllowedQuantity() {
        return this.maxAllowedQuantity;
    }

    public final List<MediaItem> getMediaItems() {
        return this.mediaItems;
    }

    public final InstamartItemMeta getMeta() {
        return this.meta;
    }

    public final String getMetaForPd() {
        return this.metaForPd;
    }

    public final InstamartItemPrice getPrice() {
        return this.price;
    }

    public final InstamartPrintAttributes getPrintAttributes() {
        return this.printAttributes;
    }

    public final Boolean getPrintItem() {
        return this.printItem;
    }

    public final String getQuantity() {
        return this.quantity;
    }

    public final String getQuantityDescription() {
        return this.quantityDescription;
    }

    public final String getSecondaryQuantityDescription() {
        return this.secondaryQuantityDescription;
    }

    public final SkuSlotInfo getSkuSlotInfo() {
        return this.skuSlotInfo;
    }

    public final String getSpin() {
        return this.spin;
    }

    public final String getSubCategoryType() {
        return this.subCategoryType;
    }

    public final Integer getSubCategoryTypeMaxAllowedQuantity() {
        return this.subCategoryTypeMaxAllowedQuantity;
    }

    public final String getSuperCategory() {
        return this.superCategory;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public final String getTaxCode() {
        return this.taxCode;
    }

    public final List<InstamartVariationTags> getVariationTags() {
        return this.variationTags;
    }

    public final Integer getWeightInGrams() {
        return this.weightInGrams;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.taxCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.commissionCode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.hsnCode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.displayName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.spin;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<String> list = this.images;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        List<MediaItem> list2 = this.mediaItems;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        InstamartItemPrice instamartItemPrice = this.price;
        int iHashCode9 = (iHashCode8 + (instamartItemPrice == null ? 0 : instamartItemPrice.hashCode())) * 31;
        String str7 = this.discount;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.quantity;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.metaForPd;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        InstamartItemMeta instamartItemMeta = this.meta;
        int iHashCode13 = (iHashCode12 + (instamartItemMeta == null ? 0 : instamartItemMeta.hashCode())) * 31;
        List<String> list3 = this.tags;
        int iHashCode14 = (iHashCode13 + (list3 == null ? 0 : list3.hashCode())) * 31;
        InstamartItemInventory instamartItemInventory = this.inventory;
        int iHashCode15 = (iHashCode14 + (instamartItemInventory == null ? 0 : instamartItemInventory.hashCode())) * 31;
        InstamartItemCartAllowedQty instamartItemCartAllowedQty = this.cartAllowedQuantity;
        int iHashCode16 = (iHashCode15 + (instamartItemCartAllowedQty == null ? 0 : instamartItemCartAllowedQty.hashCode())) * 31;
        Integer num = this.maxAllowedQuantity;
        int iHashCode17 = (iHashCode16 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.weightInGrams;
        int iHashCode18 = (iHashCode17 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.subCategoryTypeMaxAllowedQuantity;
        int iHashCode19 = (iHashCode18 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str10 = this.subCategoryType;
        int iHashCode20 = (iHashCode19 + (str10 == null ? 0 : str10.hashCode())) * 31;
        InstamartItemDimension instamartItemDimension = this.dimensions;
        int iHashCode21 = (iHashCode20 + (instamartItemDimension == null ? 0 : instamartItemDimension.hashCode())) * 31;
        String str11 = this.category;
        int iHashCode22 = (iHashCode21 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.superCategory;
        int iHashCode23 = (iHashCode22 + (str12 == null ? 0 : str12.hashCode())) * 31;
        SkuSlotInfo skuSlotInfo = this.skuSlotInfo;
        int iHashCode24 = (iHashCode23 + (skuSlotInfo == null ? 0 : skuSlotInfo.hashCode())) * 31;
        Boolean bool = this.default;
        int iHashCode25 = (iHashCode24 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str13 = this.quantityDescription;
        int iHashCode26 = (iHashCode25 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.secondaryQuantityDescription;
        int iHashCode27 = (iHashCode26 + (str14 == null ? 0 : str14.hashCode())) * 31;
        List<String> list4 = this.couponLessOffers;
        int iHashCode28 = (iHashCode27 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Boolean bool2 = this.isRxRequired;
        int iHashCode29 = (iHashCode28 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.externalPharmacyItem;
        int iHashCode30 = (iHashCode29 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        List<InstamartVariationTags> list5 = this.variationTags;
        int iHashCode31 = (iHashCode30 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<String> list6 = this.attributeTags;
        int iHashCode32 = (iHashCode31 + (list6 == null ? 0 : list6.hashCode())) * 31;
        InstamartPrintAttributes instamartPrintAttributes = this.printAttributes;
        int iHashCode33 = (iHashCode32 + (instamartPrintAttributes == null ? 0 : instamartPrintAttributes.hashCode())) * 31;
        Boolean bool4 = this.printItem;
        int iHashCode34 = (iHashCode33 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        List<InstamartItemCustomisationDetails> list7 = this.customisationDetails;
        return iHashCode34 + (list7 != null ? list7.hashCode() : 0);
    }

    public final Boolean isRxRequired() {
        return this.isRxRequired;
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.taxCode;
        String str3 = this.commissionCode;
        String str4 = this.hsnCode;
        String str5 = this.displayName;
        String str6 = this.spin;
        List<String> list = this.images;
        List<MediaItem> list2 = this.mediaItems;
        InstamartItemPrice instamartItemPrice = this.price;
        String str7 = this.discount;
        String str8 = this.quantity;
        String str9 = this.metaForPd;
        InstamartItemMeta instamartItemMeta = this.meta;
        List<String> list3 = this.tags;
        InstamartItemInventory instamartItemInventory = this.inventory;
        InstamartItemCartAllowedQty instamartItemCartAllowedQty = this.cartAllowedQuantity;
        Integer num = this.maxAllowedQuantity;
        Integer num2 = this.weightInGrams;
        Integer num3 = this.subCategoryTypeMaxAllowedQuantity;
        String str10 = this.subCategoryType;
        InstamartItemDimension instamartItemDimension = this.dimensions;
        String str11 = this.category;
        String str12 = this.superCategory;
        SkuSlotInfo skuSlotInfo = this.skuSlotInfo;
        Boolean bool = this.default;
        String str13 = this.quantityDescription;
        String str14 = this.secondaryQuantityDescription;
        List<String> list4 = this.couponLessOffers;
        Boolean bool2 = this.isRxRequired;
        Boolean bool3 = this.externalPharmacyItem;
        List<InstamartVariationTags> list5 = this.variationTags;
        List<String> list6 = this.attributeTags;
        InstamartPrintAttributes instamartPrintAttributes = this.printAttributes;
        Boolean bool4 = this.printItem;
        List<InstamartItemCustomisationDetails> list7 = this.customisationDetails;
        StringBuilder sbW = w.w("InstamartItemVariation(id=", str, ", taxCode=", str2, ", commissionCode=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", hsnCode=", str4, ", displayName=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", spin=", str6, ", images=");
        com.google.android.gms.internal.ads.a.y(sbW, list, ", mediaItems=", list2, ", price=");
        sbW.append(instamartItemPrice);
        sbW.append(", discount=");
        sbW.append(str7);
        sbW.append(", quantity=");
        androidx.compose.ui.unit.a.z(sbW, str8, ", metaForPd=", str9, ", meta=");
        sbW.append(instamartItemMeta);
        sbW.append(", tags=");
        sbW.append(list3);
        sbW.append(", inventory=");
        sbW.append(instamartItemInventory);
        sbW.append(", cartAllowedQuantity=");
        sbW.append(instamartItemCartAllowedQty);
        sbW.append(", maxAllowedQuantity=");
        a1.A(sbW, num, ", weightInGrams=", num2, ", subCategoryTypeMaxAllowedQuantity=");
        a1.y(num3, ", subCategoryType=", str10, ", dimensions=", sbW);
        sbW.append(instamartItemDimension);
        sbW.append(", category=");
        sbW.append(str11);
        sbW.append(", superCategory=");
        sbW.append(str12);
        sbW.append(", skuSlotInfo=");
        sbW.append(skuSlotInfo);
        sbW.append(", default=");
        k.A(sbW, bool, ", quantityDescription=", str13, ", secondaryQuantityDescription=");
        androidx.activity.a.A(sbW, str14, ", couponLessOffers=", list4, ", isRxRequired=");
        a1.z(sbW, bool2, ", externalPharmacyItem=", bool3, ", variationTags=");
        com.google.android.gms.internal.ads.a.y(sbW, list5, ", attributeTags=", list6, ", printAttributes=");
        sbW.append(instamartPrintAttributes);
        sbW.append(", printItem=");
        sbW.append(bool4);
        sbW.append(", customisationDetails=");
        return a1.m(sbW, list7, ")");
    }

    public /* synthetic */ InstamartItemVariation(int i2, int i3, String str, String str2, String str3, String str4, String str5, String str6, List list, List list2, InstamartItemPrice instamartItemPrice, String str7, String str8, String str9, InstamartItemMeta instamartItemMeta, List list3, InstamartItemInventory instamartItemInventory, InstamartItemCartAllowedQty instamartItemCartAllowedQty, Integer num, Integer num2, Integer num3, String str10, InstamartItemDimension instamartItemDimension, String str11, String str12, SkuSlotInfo skuSlotInfo, Boolean bool, String str13, String str14, List list4, Boolean bool2, Boolean bool3, List list5, List list6, InstamartPrintAttributes instamartPrintAttributes, Boolean bool4, List list7, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.id = null;
        } else {
            this.id = str;
        }
        if ((i2 & 2) == 0) {
            this.taxCode = null;
        } else {
            this.taxCode = str2;
        }
        if ((i2 & 4) == 0) {
            this.commissionCode = null;
        } else {
            this.commissionCode = str3;
        }
        if ((i2 & 8) == 0) {
            this.hsnCode = null;
        } else {
            this.hsnCode = str4;
        }
        if ((i2 & 16) == 0) {
            this.displayName = null;
        } else {
            this.displayName = str5;
        }
        if ((i2 & 32) == 0) {
            this.spin = null;
        } else {
            this.spin = str6;
        }
        if ((i2 & 64) == 0) {
            this.images = null;
        } else {
            this.images = list;
        }
        if ((i2 & 128) == 0) {
            this.mediaItems = null;
        } else {
            this.mediaItems = list2;
        }
        if ((i2 & 256) == 0) {
            this.price = null;
        } else {
            this.price = instamartItemPrice;
        }
        if ((i2 & 512) == 0) {
            this.discount = null;
        } else {
            this.discount = str7;
        }
        if ((i2 & 1024) == 0) {
            this.quantity = null;
        } else {
            this.quantity = str8;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.metaForPd = null;
        } else {
            this.metaForPd = str9;
        }
        if ((i2 & 4096) == 0) {
            this.meta = null;
        } else {
            this.meta = instamartItemMeta;
        }
        if ((i2 & 8192) == 0) {
            this.tags = null;
        } else {
            this.tags = list3;
        }
        if ((i2 & 16384) == 0) {
            this.inventory = null;
        } else {
            this.inventory = instamartItemInventory;
        }
        if ((32768 & i2) == 0) {
            this.cartAllowedQuantity = null;
        } else {
            this.cartAllowedQuantity = instamartItemCartAllowedQty;
        }
        if ((65536 & i2) == 0) {
            this.maxAllowedQuantity = null;
        } else {
            this.maxAllowedQuantity = num;
        }
        if ((131072 & i2) == 0) {
            this.weightInGrams = null;
        } else {
            this.weightInGrams = num2;
        }
        if ((262144 & i2) == 0) {
            this.subCategoryTypeMaxAllowedQuantity = null;
        } else {
            this.subCategoryTypeMaxAllowedQuantity = num3;
        }
        if ((524288 & i2) == 0) {
            this.subCategoryType = null;
        } else {
            this.subCategoryType = str10;
        }
        if ((1048576 & i2) == 0) {
            this.dimensions = null;
        } else {
            this.dimensions = instamartItemDimension;
        }
        if ((2097152 & i2) == 0) {
            this.category = null;
        } else {
            this.category = str11;
        }
        if ((4194304 & i2) == 0) {
            this.superCategory = null;
        } else {
            this.superCategory = str12;
        }
        if ((8388608 & i2) == 0) {
            this.skuSlotInfo = null;
        } else {
            this.skuSlotInfo = skuSlotInfo;
        }
        if ((16777216 & i2) == 0) {
            this.default = null;
        } else {
            this.default = bool;
        }
        if ((33554432 & i2) == 0) {
            this.quantityDescription = null;
        } else {
            this.quantityDescription = str13;
        }
        if ((67108864 & i2) == 0) {
            this.secondaryQuantityDescription = null;
        } else {
            this.secondaryQuantityDescription = str14;
        }
        if ((134217728 & i2) == 0) {
            this.couponLessOffers = null;
        } else {
            this.couponLessOffers = list4;
        }
        if ((268435456 & i2) == 0) {
            this.isRxRequired = null;
        } else {
            this.isRxRequired = bool2;
        }
        if ((536870912 & i2) == 0) {
            this.externalPharmacyItem = null;
        } else {
            this.externalPharmacyItem = bool3;
        }
        if ((1073741824 & i2) == 0) {
            this.variationTags = null;
        } else {
            this.variationTags = list5;
        }
        if ((i2 & Integer.MIN_VALUE) == 0) {
            this.attributeTags = null;
        } else {
            this.attributeTags = list6;
        }
        if ((i3 & 1) == 0) {
            this.printAttributes = null;
        } else {
            this.printAttributes = instamartPrintAttributes;
        }
        if ((i3 & 2) == 0) {
            this.printItem = null;
        } else {
            this.printItem = bool4;
        }
        if ((i3 & 4) == 0) {
            this.customisationDetails = null;
        } else {
            this.customisationDetails = list7;
        }
    }

    public InstamartItemVariation(String str, String str2, String str3, String str4, String str5, String str6, List<String> list, List<MediaItem> list2, InstamartItemPrice instamartItemPrice, String str7, String str8, String str9, InstamartItemMeta instamartItemMeta, List<String> list3, InstamartItemInventory instamartItemInventory, InstamartItemCartAllowedQty instamartItemCartAllowedQty, Integer num, Integer num2, Integer num3, String str10, InstamartItemDimension instamartItemDimension, String str11, String str12, SkuSlotInfo skuSlotInfo, Boolean bool, String str13, String str14, List<String> list4, Boolean bool2, Boolean bool3, List<InstamartVariationTags> list5, List<String> list6, InstamartPrintAttributes instamartPrintAttributes, Boolean bool4, List<InstamartItemCustomisationDetails> list7) {
        this.id = str;
        this.taxCode = str2;
        this.commissionCode = str3;
        this.hsnCode = str4;
        this.displayName = str5;
        this.spin = str6;
        this.images = list;
        this.mediaItems = list2;
        this.price = instamartItemPrice;
        this.discount = str7;
        this.quantity = str8;
        this.metaForPd = str9;
        this.meta = instamartItemMeta;
        this.tags = list3;
        this.inventory = instamartItemInventory;
        this.cartAllowedQuantity = instamartItemCartAllowedQty;
        this.maxAllowedQuantity = num;
        this.weightInGrams = num2;
        this.subCategoryTypeMaxAllowedQuantity = num3;
        this.subCategoryType = str10;
        this.dimensions = instamartItemDimension;
        this.category = str11;
        this.superCategory = str12;
        this.skuSlotInfo = skuSlotInfo;
        this.default = bool;
        this.quantityDescription = str13;
        this.secondaryQuantityDescription = str14;
        this.couponLessOffers = list4;
        this.isRxRequired = bool2;
        this.externalPharmacyItem = bool3;
        this.variationTags = list5;
        this.attributeTags = list6;
        this.printAttributes = instamartPrintAttributes;
        this.printItem = bool4;
        this.customisationDetails = list7;
    }

    public InstamartItemVariation() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (List) null, (InstamartItemPrice) null, (String) null, (String) null, (String) null, (InstamartItemMeta) null, (List) null, (InstamartItemInventory) null, (InstamartItemCartAllowedQty) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (InstamartItemDimension) null, (String) null, (String) null, (SkuSlotInfo) null, (Boolean) null, (String) null, (String) null, (List) null, (Boolean) null, (Boolean) null, (List) null, (List) null, (InstamartPrintAttributes) null, (Boolean) null, (List) null, -1, 7, (DefaultConstructorMarker) null);
    }
}
