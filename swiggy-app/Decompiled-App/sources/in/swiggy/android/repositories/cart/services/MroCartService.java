package in.swiggy.android.repositories.cart.services;

import android.content.SharedPreferences;
import androidx.compose.foundation.g2;
import androidx.compose.foundation.pager.s;
import androidx.compose.foundation.text.e0;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.composer.common.u;
import in.swiggy.android.menupage.utils.cart.k;
import in.swiggy.android.mvvm.viewmodels.y;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.im.feature.model.cartdata.GetIMCartData;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.LocalInstamartItem;
import in.swiggy.android.tejas.oldapi.models.cart.CartType;
import in.swiggy.android.tejas.oldapi.models.cart.v0;
import io.reactivex.internal.operators.flowable.c0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¤\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\r\u0018\u0000 £\u00022\u00020\u0001:\u0002£\u0002BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020%2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0%2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b(\u0010'J\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)H\u0016¢\u0006\u0004\b+\u0010,J%\u0010/\u001a\b\u0012\u0004\u0012\u00020.0)2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010-\u001a\u00020\u001cH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020*H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020*H\u0016¢\u0006\u0004\b7\u00106J\u000f\u00108\u001a\u00020*H\u0016¢\u0006\u0004\b8\u00106J\u000f\u00109\u001a\u00020*H\u0016¢\u0006\u0004\b9\u00106J\u000f\u0010:\u001a\u00020*H\u0016¢\u0006\u0004\b:\u00106J\u000f\u0010;\u001a\u00020*H\u0016¢\u0006\u0004\b;\u00106J\u000f\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0017H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u001cH\u0016¢\u0006\u0004\bA\u0010BJ\u0019\u0010E\u001a\u00020*2\b\u0010D\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010I\u001a\u00020*2\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020*2\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bK\u0010JJ\u0015\u0010L\u001a\b\u0012\u0004\u0012\u00020*0)H\u0016¢\u0006\u0004\bL\u0010,J\u0015\u0010N\u001a\b\u0012\u0004\u0012\u00020M0)H\u0016¢\u0006\u0004\bN\u0010,J\u0019\u0010O\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\bO\u0010PJ\u0019\u0010Q\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\bQ\u0010PJ\u0019\u0010R\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\bR\u0010PJ\u0017\u0010S\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\bS\u0010\u001eJ\u0017\u0010T\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\bT\u0010\u001eJ\u0017\u0010V\u001a\u00020U2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\bV\u0010WJ\u001f\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010%2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\bX\u0010'J\u0019\u0010Z\u001a\u0004\u0018\u00010Y2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\bZ\u0010[J\u001b\u0010\\\u001a\u0004\u0018\u00010\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\\\u0010]J!\u0010_\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010^\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b_\u0010`J\u001f\u0010b\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010a\u001a\u00020UH\u0016¢\u0006\u0004\bb\u0010cJ'\u0010e\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010d\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010%H\u0016¢\u0006\u0004\be\u0010fJ\u001f\u0010h\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010g\u001a\u00020YH\u0016¢\u0006\u0004\bh\u0010iJ'\u0010n\u001a\u00020*2\b\u0010k\u001a\u0004\u0018\u00010j2\f\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00020lH\u0016¢\u0006\u0004\bn\u0010oJ\u0019\u0010q\u001a\u00020*2\b\u0010p\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\bq\u00104J\u0017\u0010r\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\br\u00102J\u0019\u0010s\u001a\u00020*2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\bs\u00104J%\u0010u\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bu\u0010vJ-\u0010x\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u00132\u0014\u0010w\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010tH\u0016¢\u0006\u0004\bx\u0010yJ+\u0010z\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010w\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170tH\u0016¢\u0006\u0004\bz\u0010yJ%\u0010|\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00170lH\u0016¢\u0006\u0004\b|\u0010}J\u0018\u0010\u007f\u001a\u00020\u001c2\u0006\u0010~\u001a\u00020\u0002H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0011\u0010\u0081\u0001\u001a\u00020*H\u0016¢\u0006\u0005\b\u0081\u0001\u00106J\u0011\u0010\u0082\u0001\u001a\u00020*H\u0016¢\u0006\u0005\b\u0082\u0001\u00106J\u0013\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0005\b\u0083\u0001\u0010@J\u001a\u0010\u0085\u0001\u001a\u00020\u001c2\u0007\u0010\u0084\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\b\u0085\u0001\u0010\u001eJ4\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00012\u0007\u0010\u0084\u0001\u001a\u00020\u00172\u0014\u0010w\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010tH\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J#\u0010\u008a\u0001\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u00132\u0007\u0010\u0089\u0001\u001a\u00020\u001cH\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0011\u0010\u008c\u0001\u001a\u00020*H\u0002¢\u0006\u0005\b\u008c\u0001\u00106J\u0011\u0010\u008d\u0001\u001a\u00020*H\u0002¢\u0006\u0005\b\u008d\u0001\u00106J\u001d\u0010\u008e\u0001\u001a\u00020\u001c2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0005\b\u008e\u0001\u0010\u001eJ\u0016\u0010\u008f\u0001\u001a\u00020\u001c*\u00020\u0019H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001b\u0010\u0091\u0001\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0005\b\u0091\u0001\u0010\u001bJ\u001f\u0010\u0093\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0012\u0005\u0012\u00030\u0092\u00010tH\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J#\u0010\u0096\u0001\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0007\u0010\u0095\u0001\u001a\u00020\u001cH\u0002¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J#\u0010\u0099\u0001\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u00132\u0007\u0010\u0098\u0001\u001a\u00020\u0002H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u0011\u0010\u009b\u0001\u001a\u00020*H\u0002¢\u0006\u0005\b\u009b\u0001\u00106J#\u0010\u009c\u0001\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u00132\u0007\u0010\u0098\u0001\u001a\u00020\u0002H\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009a\u0001J\u001a\u0010\u009d\u0001\u001a\u00020.2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u001c\u0010 \u0001\u001a\u00030\u009f\u00012\u0007\u0010\u0084\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0006\b \u0001\u0010¡\u0001J%\u0010£\u0001\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u00172\t\b\u0002\u0010¢\u0001\u001a\u00020\u001cH\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0011\u0010¥\u0001\u001a\u00020*H\u0002¢\u0006\u0005\b¥\u0001\u00106J!\u0010§\u0001\u001a\u00020*2\r\u0010¦\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020%H\u0002¢\u0006\u0006\b§\u0001\u0010¨\u0001J!\u0010©\u0001\u001a\b\u0012\u0004\u0012\u00020\u00130%2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0005\b©\u0001\u0010'J\u0011\u0010ª\u0001\u001a\u00020*H\u0002¢\u0006\u0005\bª\u0001\u00106J1\u0010\u00ad\u0001\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u00132\u0007\u0010\u0089\u0001\u001a\u00020\u001c2\f\b\u0002\u0010¬\u0001\u001a\u0005\u0018\u00010«\u0001H\u0002¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u0019\u0010¯\u0001\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0005\b¯\u0001\u00102J#\u0010°\u0001\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u00132\u0007\u0010\u0089\u0001\u001a\u00020\u001cH\u0002¢\u0006\u0006\b°\u0001\u0010\u008b\u0001J\u0019\u0010±\u0001\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0005\b±\u0001\u00104J\u0011\u0010²\u0001\u001a\u00020*H\u0002¢\u0006\u0005\b²\u0001\u00106J\u001b\u0010³\u0001\u001a\u00030«\u00012\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0006\b³\u0001\u0010´\u0001J\u0019\u0010µ\u0001\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0005\bµ\u0001\u00104J\u0019\u0010¶\u0001\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0005\b¶\u0001\u00104J\u0019\u0010·\u0001\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0005\b·\u0001\u00102J\u0019\u0010¸\u0001\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0005\b¸\u0001\u00102J#\u0010¹\u0001\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u00132\u0007\u0010\u0098\u0001\u001a\u00020\u0002H\u0002¢\u0006\u0006\b¹\u0001\u0010\u009a\u0001J\u0019\u0010º\u0001\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0005\bº\u0001\u00104J$\u0010¼\u0001\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u00172\t\u0010»\u0001\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0005\b¼\u0001\u0010`J#\u0010½\u0001\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010^\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0005\b½\u0001\u0010`J\u001c\u0010¿\u0001\u001a\u00020*2\t\u0010¾\u0001\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0005\b¿\u0001\u00104J\"\u0010À\u0001\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010S\u001a\u00020\u001cH\u0002¢\u0006\u0006\bÀ\u0001\u0010¤\u0001J0\u0010Á\u0001\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u00172\u0014\u0010w\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010tH\u0002¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J!\u0010Ã\u0001\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010a\u001a\u00020UH\u0002¢\u0006\u0005\bÃ\u0001\u0010cJ/\u0010Ä\u0001\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u00132\u0014\u0010w\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010tH\u0002¢\u0006\u0005\bÄ\u0001\u0010yJ#\u0010Å\u0001\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u00132\u0007\u0010\u0098\u0001\u001a\u00020\u0002H\u0002¢\u0006\u0006\bÅ\u0001\u0010\u009a\u0001J\u001d\u0010Ç\u0001\u001a\u0005\u0018\u00010Æ\u00012\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u0019\u0010É\u0001\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0005\bÉ\u0001\u00104J\u0011\u0010Ê\u0001\u001a\u00020*H\u0002¢\u0006\u0005\bÊ\u0001\u00106J)\u0010Î\u0001\u001a\u00020*2\u0015\u0010Í\u0001\u001a\u0010\u0012\u0005\u0012\u00030Ì\u0001\u0012\u0004\u0012\u00020*0Ë\u0001H\u0002¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J\u0011\u0010Ð\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\bÐ\u0001\u0010@J\u0014\u0010Ñ\u0001\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J\u0011\u0010Ó\u0001\u001a\u00020*H\u0002¢\u0006\u0005\bÓ\u0001\u00106J\u0011\u0010Ô\u0001\u001a\u00020*H\u0002¢\u0006\u0005\bÔ\u0001\u00106J\u001d\u0010Õ\u0001\u001a\u0004\u0018\u00010\u00132\u0007\u0010\u0098\u0001\u001a\u00020\u0002H\u0002¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J\"\u0010×\u0001\u001a\u00020\u0013*\u00020\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0006\b×\u0001\u0010Ø\u0001J\u0018\u0010»\u0001\u001a\u0004\u0018\u00010\u0017*\u00020\u0002H\u0002¢\u0006\u0006\b»\u0001\u0010Ù\u0001J\u0016\u0010^\u001a\u0004\u0018\u00010\u0017*\u00020\u0002H\u0002¢\u0006\u0005\b^\u0010Ù\u0001J\"\u0010w\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010t*\u00020\u0002H\u0002¢\u0006\u0005\bw\u0010Ú\u0001J*\u0010x\u001a\u00020**\u00020\u00022\u0014\u0010w\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010tH\u0002¢\u0006\u0005\bx\u0010Û\u0001J\u0018\u0010¾\u0001\u001a\u0004\u0018\u00010\u0017*\u00020\u0002H\u0002¢\u0006\u0006\b¾\u0001\u0010Ù\u0001J\u0014\u0010S\u001a\u00020\u001c*\u00020\u0002H\u0002¢\u0006\u0005\bS\u0010\u0080\u0001J\u0014\u0010a\u001a\u00020U*\u00020\u0002H\u0002¢\u0006\u0005\ba\u0010Ü\u0001J \u0010Ý\u0001\u001a\u0004\u0018\u00010\u0017*\u00020\u00022\u0006\u0010^\u001a\u00020\u0017H\u0002¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J&\u0010à\u0001\u001a\u00020*2\u0007\u0010\u0098\u0001\u001a\u00020\u00022\t\b\u0002\u0010ß\u0001\u001a\u00020\u001cH\u0002¢\u0006\u0006\bà\u0001\u0010á\u0001J&\u0010â\u0001\u001a\u00020*2\u0007\u0010\u0098\u0001\u001a\u00020\u00022\t\b\u0002\u0010ß\u0001\u001a\u00020\u001cH\u0002¢\u0006\u0006\bâ\u0001\u0010á\u0001J\u0019\u0010ã\u0001\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0005\bã\u0001\u00102J\u0018\u0010ä\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020%H\u0002¢\u0006\u0006\bä\u0001\u0010å\u0001J\u0018\u0010æ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020%H\u0002¢\u0006\u0006\bæ\u0001\u0010å\u0001J\u0016\u0010ç\u0001\u001a\u00020**\u00020\u0002H\u0002¢\u0006\u0006\bç\u0001\u0010è\u0001J \u0010é\u0001\u001a\u00020\u001c*\u00020\u00022\b\u0010k\u001a\u0004\u0018\u00010jH\u0002¢\u0006\u0006\bé\u0001\u0010ê\u0001J \u0010ë\u0001\u001a\u00020\u001c*\u00020\u00022\b\u0010p\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0006\bë\u0001\u0010ì\u0001J\u001a\u0010í\u0001\u001a\u0004\u0018\u00010j*\u0004\u0018\u00010jH\u0002¢\u0006\u0006\bí\u0001\u0010î\u0001J\u0016\u0010ï\u0001\u001a\u00020\u0013*\u00020\u0013H\u0002¢\u0006\u0006\bï\u0001\u0010ð\u0001J\u0016\u0010ñ\u0001\u001a\u00020\u0017*\u00020\u001fH\u0002¢\u0006\u0006\bñ\u0001\u0010ò\u0001J\u0019\u0010ó\u0001\u001a\u0004\u0018\u00010\u0017*\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0005\bó\u0001\u0010PJ\u0017\u0010\u0084\u0001\u001a\u00020\u0017*\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0005\b\u0084\u0001\u0010PJ2\u0010ô\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010t*\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010tH\u0002¢\u0006\u0006\bô\u0001\u0010õ\u0001J7\u0010ö\u0001\u001a\u00020**\u00030Ì\u00012\u0006\u0010\u0018\u001a\u00020\u00172\u0016\u0010Í\u0001\u001a\u0011\u0012\u0005\u0012\u00030Æ\u0001\u0012\u0005\u0012\u00030Æ\u00010Ë\u0001H\u0002¢\u0006\u0006\bö\u0001\u0010÷\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010ø\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010ù\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010ú\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010û\u0001R\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010ü\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010ý\u0001R\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010þ\u0001R\u0019\u0010ÿ\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010\u0080\u0002R\u0018\u0010\u0082\u0002\u001a\u00030\u0081\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0083\u0002R$\u0010\u0085\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00020\u0084\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0002\u0010\u0086\u0002R?\u0010\u0089\u0002\u001a*\u0012\r\u0012\u000b \u0088\u0002*\u0004\u0018\u00010\u00130\u0013 \u0088\u0002*\u0013\u0012\r\u0012\u000b \u0088\u0002*\u0004\u0018\u00010\u00130\u0013\u0018\u00010l0\u0087\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u008a\u0002R%\u0010\u008b\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0005\u0012\u00030«\u00010\u0084\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0002\u0010\u0086\u0002R\u001e\u0010\u008d\u0002\u001a\t\u0012\u0004\u0012\u00020*0\u008c\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u008e\u0002R\u001e\u0010\u008f\u0002\u001a\t\u0012\u0004\u0012\u00020\u00170\u008c\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0002\u0010\u008e\u0002R\u001e\u0010\u0090\u0002\u001a\t\u0012\u0004\u0012\u00020*0\u008c\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0002\u0010\u008e\u0002R\u001e\u0010\u0091\u0002\u001a\t\u0012\u0004\u0012\u00020*0\u008c\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0002\u0010\u008e\u0002R\u001e\u0010\u0092\u0002\u001a\t\u0012\u0004\u0012\u00020M0\u008c\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u008e\u0002R^\u0010\u0094\u0002\u001aI\u0012\r\u0012\u000b \u0088\u0002*\u0004\u0018\u00010\u00020\u0002\u0012\r\u0012\u000b \u0088\u0002*\u0004\u0018\u00010\u001c0\u001c \u0088\u0002*#\u0012\r\u0012\u000b \u0088\u0002*\u0004\u0018\u00010\u00020\u0002\u0012\r\u0012\u000b \u0088\u0002*\u0004\u0018\u00010\u001c0\u001c\u0018\u00010\u0093\u00020\u0093\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0002\u0010\u0095\u0002R^\u0010\u0096\u0002\u001aI\u0012\r\u0012\u000b \u0088\u0002*\u0004\u0018\u00010\u00020\u0002\u0012\r\u0012\u000b \u0088\u0002*\u0004\u0018\u00010\u001c0\u001c \u0088\u0002*#\u0012\r\u0012\u000b \u0088\u0002*\u0004\u0018\u00010\u00020\u0002\u0012\r\u0012\u000b \u0088\u0002*\u0004\u0018\u00010\u001c0\u001c\u0018\u00010\u0093\u00020\u0093\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0002\u0010\u0095\u0002R\u0018\u0010\u0098\u0002\u001a\u00030\u0097\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0099\u0002R\u0019\u0010\u009a\u0002\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0002\u0010\u0080\u0002R\u0019\u0010\u009b\u0002\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0002\u0010\u0080\u0002R\u001b\u0010\u009c\u0002\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0002\u0010\u009d\u0002R&\u0010\u009e\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0012\u0005\u0012\u00030\u0092\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0002\u0010\u009f\u0002R\u001a\u0010 \u0002\u001a\u00030Ì\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0002\u0010¡\u0002R\u0016\u0010¢\u0002\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¢\u0002\u0010B¨\u0006¤\u0002"}, d2 = {"Lin/swiggy/android/repositories/cart/services/MroCartService;", "Lin/swiggy/android/repositories/cart/services/IMroCartService;", "Lin/swiggy/android/repositories/cart/services/ICartService;", "defaultCartService", "Lin/swiggy/android/repositories/cart/services/CartServiceFactory;", "cartServiceFactory", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "Lin/swiggy/android/repositories/saveablecontexts/a;", "persistentContextService", "Ldagger/a;", "Lin/swiggy/android/repositories/cart/interfaces/f;", "mroPrefetchService", "Lin/swiggy/android/repositories/cart/services/MroUtils;", "mroUtils", "Landroid/content/SharedPreferences;", "sharedPreferences", "<init>", "(Lin/swiggy/android/repositories/cart/services/ICartService;Lin/swiggy/android/repositories/cart/services/CartServiceFactory;Lin/swiggy/android/commons/featureFlags/IFeatureFlags;Lin/swiggy/android/repositories/saveablecontexts/a;Ldagger/a;Lin/swiggy/android/repositories/cart/services/MroUtils;Landroid/content/SharedPreferences;)V", "Lin/swiggy/android/repositories/cart/services/MroCartContext;", LogCategory.CONTEXT, "getCartService", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;)Lin/swiggy/android/repositories/cart/services/ICartService;", "", AuthorizationResponseParser.SCOPE, "Lin/swiggy/android/repositories/cart/services/MroCartScopeConfig;", "getScopeConfig", "(Ljava/lang/String;)Lin/swiggy/android/repositories/cart/services/MroCartScopeConfig;", "", "isMultiCartEnabledForScope", "(Ljava/lang/String;)Z", "Lin/swiggy/android/repositories/cart/services/MroCartEntry;", "getCartLimitReplacementEntry", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;)Lin/swiggy/android/repositories/cart/services/MroCartEntry;", "parentRestaurantId", "clearSiblingRestaurantCartsForMro", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;Ljava/lang/String;)Z", "", "getActiveCartServices", "(Ljava/lang/String;)Ljava/util/List;", "getActiveCartEntries", "Lio/reactivex/d;", "", "subscribeActiveCartChanges", "()Lio/reactivex/d;", "emitInitial", "Lin/swiggy/android/repositories/cart/services/MroCartScopeSnapshot;", "subscribeCartChangesForScope", "(Ljava/lang/String;Z)Lio/reactivex/d;", "clearFoodCart", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;)V", "clearAllFoodCarts", "(Ljava/lang/String;)V", "clearAllFoodCartsForAllScopes", "()V", "clearInstamartCart", "clearDineoutCart", "saveAllFoodCartsForAllScopes", "runCartMigrationIfNeeded", "saveInstamartCart", "Lin/swiggy/android/repositories/cart/interfaces/cart/c;", "getInstamartCart", "()Lin/swiggy/android/repositories/cart/interfaces/cart/c;", "getInstamartCartStoreId", "()Ljava/lang/String;", "isInstamartCartEmpty", "()Z", "Lin/swiggy/android/tejas/im/feature/model/cartdata/GetIMCartData;", "data", "addInstamartCartData", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/GetIMCartData;)V", "Lin/swiggy/android/repositories/cart/interfaces/e;", "listener", "setInstamartCartChangedListener", "(Lin/swiggy/android/repositories/cart/interfaces/e;)V", "removeInstamartCartChangedListener", "subscribeFoodCartFlushes", "Lin/swiggy/android/repositories/cart/services/MroFirstItemAddedEvent;", "subscribeFirstFoodItemAdded", "getReviewedFoodCartId", "(Ljava/lang/String;)Ljava/lang/String;", "getCartSource", "getCartAddressId", "shouldRefreshPage", "isMroCartSession", "", "getSubscriptionPlanId", "(Ljava/lang/String;)I", "getSelectedRestaurantIds", "Lin/swiggy/android/repositories/cart/services/MroParentCartMetadata;", "getParentCartMetadata", "(Ljava/lang/String;)Lin/swiggy/android/repositories/cart/services/MroParentCartMetadata;", "getLastInteractedCartContext", "(Ljava/lang/String;)Lin/swiggy/android/repositories/cart/services/MroCartContext;", "cartSource", "retainCartSource", "(Ljava/lang/String;Ljava/lang/String;)V", "subscriptionPlanId", "retainSubscriptionPlanId", "(Ljava/lang/String;I)V", "restaurantIds", "retainSelectedRestaurantIds", "(Ljava/lang/String;Ljava/util/List;)V", "metadata", "retainParentCartMetadata", "(Ljava/lang/String;Lin/swiggy/android/repositories/cart/services/MroParentCartMetadata;)V", "Lin/swiggy/android/tejas/feature/address/model/Address;", "address", "", "excludedCartServices", "syncDeliveryAddressToRemainingCarts", "(Lin/swiggy/android/tejas/feature/address/model/Address;Ljava/util/Set;)V", "currentAddressId", "clearStaleFoodCartDeliveryAddress", "clearCart", "clearAll", "", "getAdditionalContext", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;)Ljava/util/Map;", "additionalContext", "setAdditionalContext", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;Ljava/util/Map;)V", "mergeAdditionalContext", UserMetadata.KEYDATA_FILENAME, "removeAdditionalContextKeys", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;Ljava/util/Set;)V", "cartServiceToLaunch", "copyToDefaultCartService", "(Lin/swiggy/android/repositories/cart/services/ICartService;)Z", "onCartPageOpened", "onCartPageClosed", "getGlobalAddressId", "normalizedScope", "isMroCartSessionInternal", "Lin/swiggy/android/tejas/oldapi/models/cart/c;", "resolveCartJourneyCtx", "(Ljava/lang/String;Ljava/util/Map;)Lin/swiggy/android/tejas/oldapi/models/cart/c;", "notify", "clearCartInternal", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;Z)V", "clearAllCartsOnFoodMultiTransition", "clearAllRetainedMetadataOnFoodMultiTransition", "isMultiCartEnabled", "allowsScopedMultiCart", "(Lin/swiggy/android/repositories/cart/services/MroCartScopeConfig;)Z", "resolveScopeConfig", "Lin/swiggy/android/repositories/cart/services/MroCartScopeConfigOverride;", "getScopeConfigOverrides", "()Ljava/util/Map;", "hydrateFromStorage", "createScopedCartService", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;Z)Lin/swiggy/android/repositories/cart/services/ICartService;", "cartService", "observeScopedCartService", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;Lin/swiggy/android/repositories/cart/services/ICartService;)V", "observeDefaultCartService", "observeFoodCartEvents", "buildCartScopeSnapshot", "(Ljava/lang/String;)Lin/swiggy/android/repositories/cart/services/MroCartScopeSnapshot;", "Lin/swiggy/android/repositories/cart/services/MroUpdateCartInput;", "buildUpdateCartInput", "(Ljava/lang/String;)Lin/swiggy/android/repositories/cart/services/MroUpdateCartInput;", "suppressPrefetch", "emitScopedCartChange", "(Ljava/lang/String;Z)V", "emitDefaultCartChange", "cartServices", "emitCartChangesForServices", "(Ljava/util/List;)V", "getActiveContexts", "ensureActiveCartContextsLoaded", "", "cartCreatedAt", "addActiveCartContext", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;ZLjava/lang/Long;)V", "enforceActiveCartLimit", "removeActiveCartContext", "clearScopeRetainedMetadataIfEmpty", "persistActiveCartContexts", "getActiveCartCreatedAt", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;)J", "syncDefaultReviewedCartIdForScope", "syncDefaultCartSourceForScope", "retainLastInteractedContext", "clearLastInteractedContext", "retainLastInteractedCartMetadata", "retainLastCheckoutScope", "reviewedCartId", "retainReviewedCartId", "retainCartSourceMetadata", "cartAddressId", "updateGlobalAddressId", "retainShouldRefreshPageMetadata", "retainAdditionalContextMetadata", "(Ljava/lang/String;Ljava/util/Map;)V", "retainSubscriptionPlanIdMetadata", "applyAdditionalContextToScope", "syncScopeAdditionalContext", "Lin/swiggy/android/repositories/cart/services/MroScopeMetadata;", "getRetainedScopeMetadata", "(Ljava/lang/String;)Lin/swiggy/android/repositories/cart/services/MroScopeMetadata;", "clearRetainedMetadata", "clearAllRetainedMetadata", "Lkotlin/Function1;", "Lin/swiggy/android/repositories/cart/services/MroRetainedState;", "update", "updateRetainedState", "(Lkotlin/jvm/functions/Function1;)V", "getRetainedLastCheckoutScope", "getRetainedLastInteractedContext", "()Lin/swiggy/android/repositories/cart/services/MroCartContext;", "ensureRetainedStateLoadedLocked", "persistRetainedStateLocked", "findContextForCartService", "(Lin/swiggy/android/repositories/cart/services/ICartService;)Lin/swiggy/android/repositories/cart/services/MroCartContext;", "effectiveContext", "(Lin/swiggy/android/repositories/cart/services/ICartService;Lin/swiggy/android/repositories/cart/services/MroCartContext;)Lin/swiggy/android/repositories/cart/services/MroCartContext;", "(Lin/swiggy/android/repositories/cart/services/ICartService;)Ljava/lang/String;", "(Lin/swiggy/android/repositories/cart/services/ICartService;)Ljava/util/Map;", "(Lin/swiggy/android/repositories/cart/services/ICartService;Ljava/util/Map;)V", "(Lin/swiggy/android/repositories/cart/services/ICartService;)I", "retainCartSourceIfAllowed", "(Lin/swiggy/android/repositories/cart/services/ICartService;Ljava/lang/String;)Ljava/lang/String;", "flushCart", "clearCartService", "(Lin/swiggy/android/repositories/cart/services/ICartService;Z)V", "clearInitializedCartService", "clearDefaultCartCopyIfMatching", "getFoodCartDeliveryAddressTargets", "()Ljava/util/List;", "getFoodCartPersistenceTargets", "saveFoodCart", "(Lin/swiggy/android/repositories/cart/services/ICartService;)V", "updateDeliveryAddress", "(Lin/swiggy/android/repositories/cart/services/ICartService;Lin/swiggy/android/tejas/feature/address/model/Address;)Z", "clearStaleDeliveryAddress", "(Lin/swiggy/android/repositories/cart/services/ICartService;Ljava/lang/String;)Z", "copyForCart", "(Lin/swiggy/android/tejas/feature/address/model/Address;)Lin/swiggy/android/tejas/feature/address/model/Address;", "normalized", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;)Lin/swiggy/android/repositories/cart/services/MroCartContext;", "restaurantIdForReplacement", "(Lin/swiggy/android/repositories/cart/services/MroCartEntry;)Ljava/lang/String;", "normalizedParentRestaurantId", "normalizedAdditionalContext", "(Ljava/util/Map;)Ljava/util/Map;", "updateScopeMetadata", "(Lin/swiggy/android/repositories/cart/services/MroRetainedState;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lin/swiggy/android/repositories/cart/services/ICartService;", "Lin/swiggy/android/repositories/cart/services/CartServiceFactory;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "Lin/swiggy/android/repositories/saveablecontexts/a;", "Ldagger/a;", "Lin/swiggy/android/repositories/cart/services/MroUtils;", "Landroid/content/SharedPreferences;", "isCartPageOpen", "Z", "Ljava/util/concurrent/atomic/AtomicBoolean;", "migrationRanThisSession", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/ConcurrentHashMap;", "scopedCartServices", "Ljava/util/concurrent/ConcurrentHashMap;", "", "kotlin.jvm.PlatformType", "activeCartContexts", "Ljava/util/Set;", "activeCartCreatedAt", "Lio/reactivex/processors/b;", "activeCartChanges", "Lio/reactivex/processors/b;", "scopedCartChanges", "defaultCartChanges", "foodCartFlushes", "firstFoodItemAddedEvents", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "observedFoodCartEventServices", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "hydratingFromDiskServices", "", "retainedStateLock", "Ljava/lang/Object;", "activeCartContextsLoaded", "retainedStateLoaded", "cachedScopeConfigFlagValue", "Ljava/lang/String;", "cachedScopeConfigOverrides", "Ljava/util/Map;", "retainedState", "Lin/swiggy/android/repositories/cart/services/MroRetainedState;", "isFoodMultiCartEnabled", "Companion", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MroCartService implements IMroCartService {

    @NotNull
    private static final String ACTIVE_CART_CONTEXTS_FILE_NAME = "food_active_cart_contexts";

    @NotNull
    private static final String COMMON_CART_SCOPING_CONFIG = "common_cart_scoping_config";

    @NotNull
    private static final String INELIGIBLE_PARENT_RESTAURANT_ID = "0";

    @NotNull
    private static final String LAST_SEEN_FOOD_MULTI_ENABLED_KEY = "food_multi_cart_last_seen_enabled";
    private static final int MRO_CART_MIN_RESTAURANT_COUNT = 2;

    @NotNull
    private static final String RETAINED_STATE_FILE_NAME = "food_mro_retained_state";

    @NotNull
    private static final String TAG = "MroCartService";

    @NotNull
    private final io.reactivex.processors.b activeCartChanges;
    private final Set<MroCartContext> activeCartContexts;
    private volatile boolean activeCartContextsLoaded;

    @NotNull
    private final ConcurrentHashMap<MroCartContext, Long> activeCartCreatedAt;
    private volatile String cachedScopeConfigFlagValue;

    @NotNull
    private volatile Map<String, MroCartScopeConfigOverride> cachedScopeConfigOverrides;

    @NotNull
    private final CartServiceFactory cartServiceFactory;

    @NotNull
    private final io.reactivex.processors.b defaultCartChanges;

    @NotNull
    private final ICartService defaultCartService;

    @NotNull
    private final IFeatureFlags featureFlags;

    @NotNull
    private final io.reactivex.processors.b firstFoodItemAddedEvents;

    @NotNull
    private final io.reactivex.processors.b foodCartFlushes;
    private final ConcurrentHashMap.KeySetView<ICartService, Boolean> hydratingFromDiskServices;
    private volatile boolean isCartPageOpen;

    @NotNull
    private final AtomicBoolean migrationRanThisSession;

    @NotNull
    private final dagger.a mroPrefetchService;

    @NotNull
    private final MroUtils mroUtils;
    private final ConcurrentHashMap.KeySetView<ICartService, Boolean> observedFoodCartEventServices;

    @NotNull
    private final in.swiggy.android.repositories.saveablecontexts.a persistentContextService;

    @NotNull
    private MroRetainedState retainedState;
    private volatile boolean retainedStateLoaded;

    @NotNull
    private final Object retainedStateLock;

    @NotNull
    private final io.reactivex.processors.b scopedCartChanges;

    @NotNull
    private final ConcurrentHashMap<MroCartContext, ICartService> scopedCartServices;

    @NotNull
    private final SharedPreferences sharedPreferences;

    public MroCartService(@NotNull ICartService iCartService, @NotNull CartServiceFactory cartServiceFactory, @NotNull IFeatureFlags iFeatureFlags, @NotNull in.swiggy.android.repositories.saveablecontexts.a aVar, @NotNull dagger.a aVar2, @NotNull MroUtils mroUtils, @NotNull SharedPreferences sharedPreferences) {
        iCartService.getClass();
        cartServiceFactory.getClass();
        iFeatureFlags.getClass();
        aVar.getClass();
        aVar2.getClass();
        mroUtils.getClass();
        sharedPreferences.getClass();
        this.defaultCartService = iCartService;
        this.cartServiceFactory = cartServiceFactory;
        this.featureFlags = iFeatureFlags;
        this.persistentContextService = aVar;
        this.mroPrefetchService = aVar2;
        this.mroUtils = mroUtils;
        this.sharedPreferences = sharedPreferences;
        this.migrationRanThisSession = new AtomicBoolean(false);
        this.scopedCartServices = new ConcurrentHashMap<>();
        this.activeCartContexts = Collections.synchronizedSet(new LinkedHashSet());
        this.activeCartCreatedAt = new ConcurrentHashMap<>();
        this.activeCartChanges = new io.reactivex.processors.c().r();
        this.scopedCartChanges = new io.reactivex.processors.c().r();
        this.defaultCartChanges = new io.reactivex.processors.c().r();
        this.foodCartFlushes = new io.reactivex.processors.c().r();
        this.firstFoodItemAddedEvents = new io.reactivex.processors.c().r();
        this.observedFoodCartEventServices = ConcurrentHashMap.newKeySet();
        this.hydratingFromDiskServices = ConcurrentHashMap.newKeySet();
        this.retainedStateLock = new Object();
        this.cachedScopeConfigOverrides = p0.c();
        this.retainedState = new MroRetainedState(null, null, null, null, 15, null);
        observeDefaultCartService();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    public final void addActiveCartContext(MroCartContext context, boolean notify, Long cartCreatedAt) {
        long jCurrentTimeMillis;
        ensureActiveCartContextsLoaded();
        MroCartContext mroCartContextNormalized = normalized(context);
        if (this.activeCartContexts.add(mroCartContextNormalized)) {
            if (cartCreatedAt == null) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                if (cartCreatedAt.longValue() <= 0) {
                    cartCreatedAt = null;
                }
                if (cartCreatedAt != null) {
                    jCurrentTimeMillis = cartCreatedAt.longValue();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            this.activeCartCreatedAt.putIfAbsent(mroCartContextNormalized, Long.valueOf(jCurrentTimeMillis));
            enforceActiveCartLimit(mroCartContextNormalized);
            persistActiveCartContexts();
            if (notify) {
                emitScopedCartChange$default(this, mroCartContextNormalized.getScope(), false, 2, null);
            }
        }
    }

    public static /* synthetic */ void addActiveCartContext$default(MroCartService mroCartService, MroCartContext mroCartContext, boolean z, Long l2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            l2 = null;
        }
        mroCartService.addActiveCartContext(mroCartContext, z, l2);
    }

    private final Map<String, String> additionalContext(ICartService iCartService) {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        return normalizedAdditionalContext(cart != null ? cart.o0() : null);
    }

    private final boolean allowsScopedMultiCart(MroCartScopeConfig mroCartScopeConfig) {
        return mroCartScopeConfig.getAllowsMultiCart() && mroCartScopeConfig.getMaxActiveCarts() > 1;
    }

    private final void applyAdditionalContextToScope(MroCartContext context, Map<String, String> additionalContext) {
        MroCartContext mroCartContextNormalized = normalized(context);
        String scope = mroCartContextNormalized.getScope();
        Set<MroCartContext> setKeySet = this.scopedCartServices.keySet();
        setKeySet.getClass();
        Set<MroCartContext> set = setKeySet;
        ArrayList arrayList = new ArrayList(b0.q(set, 10));
        for (MroCartContext mroCartContext : set) {
            mroCartContext.getClass();
            arrayList.add(normalized(mroCartContext));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (Intrinsics.e(((MroCartContext) obj).getScope(), scope)) {
                arrayList2.add(obj);
            }
        }
        LinkedHashSet linkedHashSetH0 = CollectionsKt.H0(arrayList2);
        if (!StringsKt.T(mroCartContextNormalized.getRestaurantId())) {
            linkedHashSetH0.add(mroCartContextNormalized);
        }
        Iterator it = linkedHashSetH0.iterator();
        while (it.hasNext()) {
            ICartService iCartService = this.scopedCartServices.get((MroCartContext) it.next());
            if (iCartService != null) {
                setAdditionalContext(iCartService, additionalContext);
            }
        }
    }

    private final MroCartScopeSnapshot buildCartScopeSnapshot(String scope) {
        String strNormalizedScope = normalizedScope(scope);
        List<MroCartEntry> activeCartEntries = getActiveCartEntries(strNormalizedScope);
        List<MroCartEntry> list = activeCartEntries;
        Iterator<T> it = list.iterator();
        int iA0 = 0;
        while (it.hasNext()) {
            iA0 += ((MroCartEntry) it.next()).getCart().a0();
        }
        ArrayList arrayList = new ArrayList();
        for (MroCartEntry mroCartEntry : list) {
            String restaurantId = mroCartEntry.getContext().getRestaurantId();
            if (StringsKt.T(restaurantId)) {
                String strG0 = mroCartEntry.getCart().g0();
                if (strG0 == null) {
                    strG0 = "";
                }
                restaurantId = strG0;
            }
            if (StringsKt.T(restaurantId)) {
                restaurantId = null;
            }
            if (restaurantId != null) {
                arrayList.add(restaurantId);
            }
        }
        return new MroCartScopeSnapshot(strNormalizedScope, activeCartEntries, iA0, CollectionsKt.E0(CollectionsKt.H0(arrayList)), activeCartEntries.isEmpty() || iA0 <= 0);
    }

    private final MroUpdateCartInput buildUpdateCartInput(String normalizedScope) {
        List<MroCartEntry> activeCartEntries = getActiveCartEntries(normalizedScope);
        Iterator<T> it = activeCartEntries.iterator();
        int iA0 = 0;
        while (it.hasNext()) {
            iA0 += ((MroCartEntry) it.next()).getCart().a0();
        }
        return new MroUpdateCartInput(normalizedScope, activeCartEntries, activeCartEntries.isEmpty() || iA0 <= 0, getCartSource(normalizedScope), getParentCartMetadata(normalizedScope));
    }

    private final String cartAddressId(ICartService iCartService) {
        Address addressM;
        String id;
        String string;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        if (cart == null || (addressM = cart.M()) == null || (id = addressM.getId()) == null || (string = id.toString()) == null || StringsKt.T(string)) {
            return null;
        }
        return string;
    }

    private final String cartSource(ICartService iCartService) {
        in.swiggy.android.repositories.cart.data.a aVar;
        String str;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        in.swiggy.android.repositories.cart.impl.a aVar2 = cart instanceof in.swiggy.android.repositories.cart.impl.a ? (in.swiggy.android.repositories.cart.impl.a) cart : null;
        if (aVar2 == null || (aVar = aVar2.f62754a) == null || (str = aVar.H) == null || StringsKt.T(str)) {
            return null;
        }
        return str;
    }

    private final void clearAllCartsOnFoodMultiTransition() {
        List listE0;
        ICartService iCartService;
        clearCartService$default(this, this.defaultCartService, false, 2, null);
        clearAllRetainedMetadataOnFoodMultiTransition();
        emitDefaultCartChange();
        ensureActiveCartContextsLoaded();
        Set<MroCartContext> set = this.activeCartContexts;
        set.getClass();
        synchronized (set) {
            Set<MroCartContext> set2 = this.activeCartContexts;
            set2.getClass();
            listE0 = CollectionsKt.E0(set2);
        }
        List<MroCartContext> list = listE0;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((MroCartContext) it.next()).getScope());
        }
        Set setI0 = CollectionsKt.I0(arrayList);
        for (MroCartContext mroCartContext : list) {
            synchronized (this.scopedCartServices) {
                iCartService = this.scopedCartServices.get(mroCartContext);
            }
            if (iCartService != null) {
                clearCartService(iCartService, false);
            } else {
                CartServiceFactory cartServiceFactory = this.cartServiceFactory;
                mroCartContext.getClass();
                cartServiceFactory.wipePersistedCart(mroCartContext);
            }
        }
        Set<MroCartContext> set3 = this.activeCartContexts;
        set3.getClass();
        synchronized (set3) {
            this.activeCartContexts.clear();
            this.activeCartCreatedAt.clear();
            ((in.swiggy.android.repositories.saveablecontexts.c) this.persistentContextService).j(ACTIVE_CART_CONTEXTS_FILE_NAME);
        }
        Iterator it2 = setI0.iterator();
        while (it2.hasNext()) {
            ((k) ((in.swiggy.android.repositories.cart.interfaces.f) this.mroPrefetchService.get())).m((String) it2.next());
        }
    }

    private final void clearAllRetainedMetadata() {
        if (isMultiCartEnabled(null)) {
            synchronized (this.retainedStateLock) {
                ensureRetainedStateLoadedLocked();
                this.retainedState = new MroRetainedState(null, null, null, null, 15, null);
                ((in.swiggy.android.repositories.saveablecontexts.c) this.persistentContextService).j(RETAINED_STATE_FILE_NAME);
            }
        }
    }

    private final void clearAllRetainedMetadataOnFoodMultiTransition() {
        synchronized (this.retainedStateLock) {
            ensureRetainedStateLoadedLocked();
            this.retainedState = new MroRetainedState(null, null, null, null, 15, null);
            ((in.swiggy.android.repositories.saveablecontexts.c) this.persistentContextService).j(RETAINED_STATE_FILE_NAME);
        }
    }

    private final void clearCartInternal(MroCartContext context, boolean notify) {
        ICartService iCartServiceCreateScopedCartService = null;
        if (!isMultiCartEnabled(context.getScope()) || StringsKt.T(context.getRestaurantId())) {
            clearCartService$default(this, this.defaultCartService, false, 2, null);
            emitDefaultCartChange();
            return;
        }
        ensureActiveCartContextsLoaded();
        MroCartContext mroCartContextNormalized = normalized(context);
        synchronized (this.scopedCartServices) {
            ICartService iCartService = this.scopedCartServices.get(mroCartContextNormalized);
            if (iCartService != null) {
                iCartServiceCreateScopedCartService = iCartService;
            } else if (this.activeCartContexts.contains(mroCartContextNormalized)) {
                iCartServiceCreateScopedCartService = createScopedCartService(mroCartContextNormalized, true);
            }
        }
        if (iCartServiceCreateScopedCartService == null) {
            return;
        }
        clearCartService(iCartServiceCreateScopedCartService, !isMroCartSessionInternal(mroCartContextNormalized.getScope()));
        clearDefaultCartCopyIfMatching(mroCartContextNormalized);
        removeActiveCartContext(mroCartContextNormalized, notify);
        clearScopeRetainedMetadataIfEmpty(mroCartContextNormalized.getScope());
    }

    private final void clearCartService(final ICartService cartService, final boolean flushCart) {
        if (cartService.getCart() == null) {
            cartService.setOnCartChangedListener(new in.swiggy.android.repositories.cart.interfaces.a() { // from class: in.swiggy.android.repositories.cart.services.MroCartService.clearCartService.1
                @Override // in.swiggy.android.repositories.cart.interfaces.a
                public void onCartChanged() {
                    cartService.removeOnCartChangedListener(this);
                    this.clearInitializedCartService(cartService, flushCart);
                }
            });
        } else {
            clearInitializedCartService(cartService, flushCart);
        }
    }

    public static /* synthetic */ void clearCartService$default(MroCartService mroCartService, ICartService iCartService, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        mroCartService.clearCartService(iCartService, z);
    }

    private final void clearDefaultCartCopyIfMatching(MroCartContext context) {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = this.defaultCartService.getCart();
        if (cart != null && !cart.isEmpty() && Intrinsics.e(cart.g0(), context.getRestaurantId()) && Intrinsics.e(getRetainedLastCheckoutScope(), context.getScope())) {
            clearCartService(this.defaultCartService, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearInitializedCartService(ICartService cartService, boolean flushCart) {
        cartService.wipe();
        if (flushCart) {
            cartService.subscribeToFlushCart().onNext(Boolean.TRUE);
        }
        cartService.switchCart(CartType.REGULAR);
    }

    public static /* synthetic */ void clearInitializedCartService$default(MroCartService mroCartService, ICartService iCartService, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        mroCartService.clearInitializedCartService(iCartService, z);
    }

    private final void clearLastInteractedContext(MroCartContext context) {
        MroCartContext mroCartContextNormalized = normalized(context);
        if (isMultiCartEnabled(mroCartContextNormalized.getScope())) {
            updateRetainedState(new in.swiggy.android.orderdetails.viewmodel.account.c(6, this, mroCartContextNormalized));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit clearLastInteractedContext$lambda$0(MroCartService mroCartService, MroCartContext mroCartContext, MroRetainedState mroRetainedState) {
        mroRetainedState.getClass();
        MroCartContext lastInteractedContext = mroRetainedState.getLastInteractedContext();
        if (Intrinsics.e(lastInteractedContext != null ? mroCartService.normalized(lastInteractedContext) : null, mroCartContext)) {
            mroRetainedState.setLastInteractedContext(null);
        }
        return Unit.f87273a;
    }

    private final void clearRetainedMetadata(String scope) {
        String strNormalizedScope = normalizedScope(scope);
        if (isMultiCartEnabled(strNormalizedScope)) {
            updateRetainedState(new h(this, strNormalizedScope, 4));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit clearRetainedMetadata$lambda$0(MroCartService mroCartService, String str, MroRetainedState mroRetainedState) {
        String scope;
        mroRetainedState.getClass();
        f0.A(mroRetainedState.getScopeMetadata(), new h(mroCartService, str, 0));
        if (Intrinsics.e(mroCartService.normalizedScope(mroRetainedState.getLastCheckoutScope()), str)) {
            mroRetainedState.setLastCheckoutScope(CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE);
        }
        MroCartContext lastInteractedContext = mroRetainedState.getLastInteractedContext();
        if (Intrinsics.e((lastInteractedContext == null || (scope = lastInteractedContext.getScope()) == null) ? null : mroCartService.normalizedScope(scope), str)) {
            mroRetainedState.setLastInteractedContext(null);
        }
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean clearRetainedMetadata$lambda$0$0(MroCartService mroCartService, String str, MroScopeMetadata mroScopeMetadata) {
        mroScopeMetadata.getClass();
        return Intrinsics.e(mroCartService.normalizedScope(mroScopeMetadata.getScope()), str);
    }

    private final void clearScopeRetainedMetadataIfEmpty(String scope) {
        if (getActiveContexts(scope).isEmpty()) {
            clearRetainedMetadata(scope);
        }
    }

    private final boolean clearStaleDeliveryAddress(ICartService iCartService, String str) {
        Address addressM;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        if (cart == null || (addressM = cart.M()) == null || Intrinsics.e(addressM.getId(), str)) {
            return false;
        }
        cart.t(null);
        iCartService.save();
        return true;
    }

    private final Address copyForCart(Address address) {
        if (address != null) {
            return (Address) m.t().a(m.t().c(address), Address.class);
        }
        return null;
    }

    private final ICartService createScopedCartService(MroCartContext context, boolean hydrateFromStorage) {
        CartServiceFactory cartServiceFactory = this.cartServiceFactory;
        ICartService iCartServiceCreateHydrated = hydrateFromStorage ? cartServiceFactory.createHydrated(context) : cartServiceFactory.createEmpty(context);
        if (hydrateFromStorage) {
            this.hydratingFromDiskServices.add(iCartServiceCreateHydrated);
        }
        observeScopedCartService(context, iCartServiceCreateHydrated);
        observeFoodCartEvents(context, iCartServiceCreateHydrated);
        syncScopeAdditionalContext(context, iCartServiceCreateHydrated);
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartServiceCreateHydrated.getCart();
        if (cart == null || cart.isEmpty()) {
            removeActiveCartContext(context, false);
        } else {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = iCartServiceCreateHydrated.getCart();
            addActiveCartContext(context, false, cart2 != null ? Long.valueOf(cart2.r()) : null);
        }
        this.scopedCartServices.put(context, iCartServiceCreateHydrated);
        return iCartServiceCreateHydrated;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final MroCartContext effectiveContext(ICartService iCartService, MroCartContext mroCartContext) {
        int i2 = 2;
        String str = null;
        Object[] objArr = 0;
        if (mroCartContext == null) {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
            String strG0 = cart != null ? cart.g0() : null;
            if (strG0 == null) {
                strG0 = "";
            }
            mroCartContext = new MroCartContext(strG0, str, i2, objArr == true ? 1 : 0);
        }
        MroCartContext mroCartContextNormalized = normalized(mroCartContext);
        if (!StringsKt.T(mroCartContextNormalized.getRestaurantId())) {
            return mroCartContextNormalized;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = iCartService.getCart();
        String strG1 = cart2 != null ? cart2.g0() : null;
        return MroCartContext.copy$default(mroCartContextNormalized, strG1 != null ? strG1 : "", null, 2, null);
    }

    public static /* synthetic */ MroCartContext effectiveContext$default(MroCartService mroCartService, ICartService iCartService, MroCartContext mroCartContext, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            mroCartContext = null;
        }
        return mroCartService.effectiveContext(iCartService, mroCartContext);
    }

    private final void emitCartChangesForServices(List<? extends ICartService> cartServices) {
        List<? extends ICartService> list = cartServices;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            MroCartContext mroCartContextFindContextForCartService = findContextForCartService((ICartService) it.next());
            String scope = mroCartContextFindContextForCartService != null ? mroCartContextFindContextForCartService.getScope() : null;
            if (scope != null) {
                arrayList.add(scope);
            }
        }
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(normalizedScope((String) it2.next()));
        }
        Iterator it3 = CollectionsKt.I0(arrayList2).iterator();
        while (it3.hasNext()) {
            this.scopedCartChanges.onNext((String) it3.next());
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it4 = list.iterator();
            while (it4.hasNext()) {
                if (((ICartService) it4.next()) == this.defaultCartService) {
                    this.defaultCartChanges.onNext(Unit.f87273a);
                    break;
                }
            }
        }
        this.activeCartChanges.onNext(Unit.f87273a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitDefaultCartChange() {
        io.reactivex.processors.b bVar = this.defaultCartChanges;
        Unit unit = Unit.f87273a;
        bVar.onNext(unit);
        this.activeCartChanges.onNext(unit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitScopedCartChange(String scope, boolean suppressPrefetch) {
        String strNormalizedScope = normalizedScope(scope);
        this.scopedCartChanges.onNext(strNormalizedScope);
        this.activeCartChanges.onNext(Unit.f87273a);
        if (suppressPrefetch || this.isCartPageOpen || ((k) ((in.swiggy.android.repositories.cart.interfaces.f) this.mroPrefetchService.get())).f56776k.get() > 0 || !isMroCartSessionInternal(strNormalizedScope)) {
            return;
        }
        in.swiggy.android.repositories.cart.interfaces.f fVar = (in.swiggy.android.repositories.cart.interfaces.f) this.mroPrefetchService.get();
        MroUpdateCartInput mroUpdateCartInputBuildUpdateCartInput = buildUpdateCartInput(strNormalizedScope);
        k kVar = (k) fVar;
        kVar.getClass();
        mroUpdateCartInputBuildUpdateCartInput.getClass();
        String scope2 = mroUpdateCartInputBuildUpdateCartInput.getScope();
        if (kVar.f56776k.get() > 0) {
            return;
        }
        kVar.h(scope2);
        if (kVar.a(scope2)) {
            if (!mroUpdateCartInputBuildUpdateCartInput.isEmpty()) {
                kVar.n(mroUpdateCartInputBuildUpdateCartInput);
                return;
            }
            if (((in.swiggy.android.repositories.saveablecontexts.f) kVar.f56769d).T()) {
                kVar.m(scope2);
            }
            kVar.k(scope2);
        }
    }

    public static /* synthetic */ void emitScopedCartChange$default(MroCartService mroCartService, String str, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        mroCartService.emitScopedCartChange(str, z);
    }

    private final void enforceActiveCartLimit(MroCartContext context) {
        Iterable<MroCartContext> iterableW0;
        ICartService iCartServiceCreateScopedCartService;
        MroCartContext mroCartContextNormalized = normalized(context);
        Set<MroCartContext> set = this.activeCartContexts;
        set.getClass();
        synchronized (set) {
            try {
                Set<MroCartContext> set2 = this.activeCartContexts;
                set2.getClass();
                Set<MroCartContext> set3 = set2;
                ArrayList arrayList = new ArrayList(b0.q(set3, 10));
                for (MroCartContext mroCartContext : set3) {
                    mroCartContext.getClass();
                    arrayList.add(normalized(mroCartContext));
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!StringsKt.T(((MroCartContext) obj).getRestaurantId())) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : arrayList2) {
                    if (Intrinsics.e(((MroCartContext) obj2).getScope(), mroCartContextNormalized.getScope())) {
                        arrayList3.add(obj2);
                    }
                }
                int size = arrayList3.size() - resolveScopeConfig(mroCartContextNormalized.getScope()).getMaxActiveCarts();
                if (size <= 0) {
                    iterableW0 = EmptyList.f87280a;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : arrayList3) {
                        if (!Intrinsics.e((MroCartContext) obj3, mroCartContextNormalized)) {
                            arrayList4.add(obj3);
                        }
                    }
                    iterableW0 = CollectionsKt.w0(arrayList4, size);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (MroCartContext mroCartContext2 : iterableW0) {
            synchronized (this.scopedCartServices) {
                iCartServiceCreateScopedCartService = this.scopedCartServices.get(mroCartContext2);
                if (iCartServiceCreateScopedCartService == null) {
                    iCartServiceCreateScopedCartService = createScopedCartService(mroCartContext2, true);
                }
            }
            clearCartService$default(this, iCartServiceCreateScopedCartService, false, 2, null);
            removeActiveCartContext(mroCartContext2, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0069 A[Catch: all -> 0x004c, TryCatch #1 {all -> 0x004c, blocks: (B:7:0x000b, B:15:0x002b, B:18:0x0032, B:20:0x0036, B:22:0x003e, B:38:0x0087, B:39:0x0096, B:41:0x009c, B:42:0x00bb, B:43:0x00c4, B:45:0x00ca, B:47:0x00df, B:48:0x00e3, B:49:0x00e7, B:51:0x00ed, B:56:0x0118, B:58:0x0121, B:57:0x011d, B:30:0x004f, B:31:0x0063, B:33:0x0069, B:35:0x0071, B:36:0x0083, B:37:0x0086, B:59:0x0129, B:14:0x0023, B:11:0x0011), top: B:66:0x000b, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0071 A[Catch: all -> 0x004c, LOOP:3: B:31:0x0063->B:35:0x0071, LOOP_END, TryCatch #1 {all -> 0x004c, blocks: (B:7:0x000b, B:15:0x002b, B:18:0x0032, B:20:0x0036, B:22:0x003e, B:38:0x0087, B:39:0x0096, B:41:0x009c, B:42:0x00bb, B:43:0x00c4, B:45:0x00ca, B:47:0x00df, B:48:0x00e3, B:49:0x00e7, B:51:0x00ed, B:56:0x0118, B:58:0x0121, B:57:0x011d, B:30:0x004f, B:31:0x0063, B:33:0x0069, B:35:0x0071, B:36:0x0083, B:37:0x0086, B:59:0x0129, B:14:0x0023, B:11:0x0011), top: B:66:0x000b, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0083 A[SYNTHETIC] */
    private final void ensureActiveCartContextsLoaded() {
        Object failure;
        int i2;
        int i3;
        if (this.activeCartContextsLoaded) {
            return;
        }
        Set<MroCartContext> set = this.activeCartContexts;
        set.getClass();
        synchronized (set) {
            try {
                if (this.activeCartContextsLoaded) {
                    return;
                }
                try {
                    kotlin.k kVar = Result.b;
                    failure = (MroCartContextIndex) ((in.swiggy.android.repositories.saveablecontexts.c) this.persistentContextService).h(MroCartContextIndex.class, ACTIVE_CART_CONTEXTS_FILE_NAME);
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (failure instanceof Result.Failure) {
                    failure = null;
                }
                MroCartContextIndex mroCartContextIndex = (MroCartContextIndex) failure;
                if (mroCartContextIndex != null) {
                    List<MroCartContextRecord> records = mroCartContextIndex.getRecords();
                    if (records == null) {
                        List<MroCartContext> contexts = mroCartContextIndex.getContexts();
                        records = new ArrayList<>(b0.q(contexts, 10));
                        i2 = 0;
                        for (Object obj : contexts) {
                            i3 = i2 + 1;
                            if (i2 >= 0) {
                                a0.p();
                                throw null;
                            }
                            records.add(new MroCartContextRecord((MroCartContext) obj, System.currentTimeMillis() + ((long) i2)));
                            i2 = i3;
                        }
                    } else {
                        if (records.isEmpty()) {
                            records = null;
                        }
                        if (records == null) {
                            List<MroCartContext> contexts2 = mroCartContextIndex.getContexts();
                            records = new ArrayList<>(b0.q(contexts2, 10));
                            i2 = 0;
                            while (r1.hasNext()) {
                                i3 = i2 + 1;
                                if (i2 >= 0) {
                                    a0.p();
                                    throw null;
                                }
                                records.add(new MroCartContextRecord((MroCartContext) obj, System.currentTimeMillis() + ((long) i2)));
                                i2 = i3;
                            }
                        }
                    }
                    List<MroCartContextRecord> list = records;
                    ArrayList arrayList = new ArrayList(b0.q(list, 10));
                    for (MroCartContextRecord mroCartContextRecord : list) {
                        arrayList.add(new Pair(normalized(mroCartContextRecord.getContext()), Long.valueOf(mroCartContextRecord.getCreatedAt())));
                    }
                    ArrayList<Pair> arrayList2 = new ArrayList();
                    for (Object obj2 : arrayList) {
                        if (!StringsKt.T(((MroCartContext) ((Pair) obj2).f87263a).getRestaurantId())) {
                            arrayList2.add(obj2);
                        }
                    }
                    for (Pair pair : arrayList2) {
                        MroCartContext mroCartContext = (MroCartContext) pair.f87263a;
                        long jLongValue = ((Number) pair.b).longValue();
                        this.activeCartContexts.add(mroCartContext);
                        ConcurrentHashMap<MroCartContext, Long> concurrentHashMap = this.activeCartCreatedAt;
                        Long lValueOf = Long.valueOf(jLongValue);
                        if (lValueOf.longValue() <= 0) {
                            lValueOf = null;
                        }
                        concurrentHashMap.put(mroCartContext, Long.valueOf(lValueOf != null ? lValueOf.longValue() : System.currentTimeMillis()));
                    }
                }
                this.activeCartContextsLoaded = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void ensureRetainedStateLoadedLocked() {
        Object failure;
        MroCartContext mroCartContextNormalized;
        if (this.retainedStateLoaded) {
            return;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = (MroRetainedState) ((in.swiggy.android.repositories.saveablecontexts.c) this.persistentContextService).h(MroRetainedState.class, RETAINED_STATE_FILE_NAME);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        MroCartContext mroCartContext = null;
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        MroRetainedState mroRetainedState = (MroRetainedState) failure;
        if (mroRetainedState == null) {
            mroRetainedState = new MroRetainedState(null, null, null, null, 15, null);
        }
        this.retainedState = mroRetainedState;
        mroRetainedState.setLastCheckoutScope(normalizedScope(mroRetainedState.getLastCheckoutScope()));
        MroRetainedState mroRetainedState2 = this.retainedState;
        MroCartContext lastInteractedContext = mroRetainedState2.getLastInteractedContext();
        if (lastInteractedContext != null && (mroCartContextNormalized = normalized(lastInteractedContext)) != null && !StringsKt.T(mroCartContextNormalized.getRestaurantId())) {
            mroCartContext = mroCartContextNormalized;
        }
        mroRetainedState2.setLastInteractedContext(mroCartContext);
        MroRetainedState mroRetainedState3 = this.retainedState;
        List<MroScopeMetadata> scopeMetadata = mroRetainedState3.getScopeMetadata();
        ArrayList arrayList = new ArrayList(b0.q(scopeMetadata, 10));
        for (MroScopeMetadata mroScopeMetadata : scopeMetadata) {
            arrayList.add(MroScopeMetadata.copy$default(mroScopeMetadata, normalizedScope(mroScopeMetadata.getScope()), null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, false, null, 4194302, null));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (hashSet.add(((MroScopeMetadata) obj).getScope())) {
                arrayList2.add(obj);
            }
        }
        mroRetainedState3.setScopeMetadata(new ArrayList(arrayList2));
        this.retainedStateLoaded = true;
    }

    private final MroCartContext findContextForCartService(ICartService cartService) {
        Object next;
        MroCartContext mroCartContext;
        Set<Map.Entry<MroCartContext, ICartService>> setEntrySet = this.scopedCartServices.entrySet();
        setEntrySet.getClass();
        Iterator<T> it = setEntrySet.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Map.Entry) next).getValue() != cartService);
        Map.Entry entry = (Map.Entry) next;
        if (entry == null || (mroCartContext = (MroCartContext) entry.getKey()) == null) {
            return null;
        }
        return normalized(mroCartContext);
    }

    private final long getActiveCartCreatedAt(MroCartContext context) {
        Long l2 = this.activeCartCreatedAt.get(normalized(context));
        if (l2 != null) {
            return l2.longValue();
        }
        return 0L;
    }

    private final List<MroCartContext> getActiveContexts(String scope) {
        List listE0;
        ensureActiveCartContextsLoaded();
        String strNormalizedScope = scope != null ? normalizedScope(scope) : null;
        Set<MroCartContext> set = this.activeCartContexts;
        set.getClass();
        synchronized (set) {
            Set<MroCartContext> set2 = this.activeCartContexts;
            set2.getClass();
            listE0 = CollectionsKt.E0(set2);
        }
        List<MroCartContext> list = listE0;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        for (MroCartContext mroCartContext : list) {
            mroCartContext.getClass();
            arrayList.add(normalized(mroCartContext));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            MroCartContext mroCartContext2 = (MroCartContext) obj;
            if (!StringsKt.T(mroCartContext2.getRestaurantId()) && (strNormalizedScope == null || Intrinsics.e(mroCartContext2.getScope(), strNormalizedScope))) {
                if (isMultiCartEnabled(mroCartContext2.getScope())) {
                    arrayList2.add(obj);
                }
            }
        }
        return CollectionsKt.E0(CollectionsKt.H0(arrayList2));
    }

    private final List<ICartService> getFoodCartDeliveryAddressTargets() {
        if (!isMultiCartEnabled(null)) {
            return z.c(this.defaultCartService);
        }
        List<MroCartContext> activeContexts = getActiveContexts(null);
        ArrayList arrayList = new ArrayList(b0.q(activeContexts, 10));
        Iterator<T> it = activeContexts.iterator();
        while (it.hasNext()) {
            arrayList.add(getCartService((MroCartContext) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = ((ICartService) obj).getCart();
            if (cart != null && !cart.isEmpty()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayListJ0 = CollectionsKt.j0(arrayList2, z.c(this.defaultCartService));
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayListJ0) {
            if (hashSet.add(Integer.valueOf(System.identityHashCode((ICartService) obj2)))) {
                arrayList3.add(obj2);
            }
        }
        return arrayList3;
    }

    private final List<ICartService> getFoodCartPersistenceTargets() {
        boolean zIsMultiCartEnabled = isMultiCartEnabled(null);
        ICartService iCartService = this.defaultCartService;
        if (!zIsMultiCartEnabled) {
            return z.c(iCartService);
        }
        ArrayList arrayListJ0 = CollectionsKt.j0(getActiveCartServices(null), z.c(iCartService));
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListJ0) {
            if (hashSet.add(Integer.valueOf(System.identityHashCode((ICartService) obj)))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final String getGlobalAddressId() {
        String cartAddressId;
        synchronized (this.retainedStateLock) {
            ensureRetainedStateLoadedLocked();
            cartAddressId = this.retainedState.getCartAddressId();
        }
        return cartAddressId;
    }

    private final String getRetainedLastCheckoutScope() {
        String strNormalizedScope;
        synchronized (this.retainedStateLock) {
            ensureRetainedStateLoadedLocked();
            strNormalizedScope = normalizedScope(this.retainedState.getLastCheckoutScope());
        }
        return strNormalizedScope;
    }

    private final MroCartContext getRetainedLastInteractedContext() {
        MroCartContext mroCartContextNormalized;
        synchronized (this.retainedStateLock) {
            ensureRetainedStateLoadedLocked();
            MroCartContext lastInteractedContext = this.retainedState.getLastInteractedContext();
            mroCartContextNormalized = lastInteractedContext != null ? normalized(lastInteractedContext) : null;
        }
        return mroCartContextNormalized;
    }

    private final MroScopeMetadata getRetainedScopeMetadata(String scope) {
        Object next;
        MroScopeMetadata mroScopeMetadata;
        synchronized (this.retainedStateLock) {
            try {
                ensureRetainedStateLoadedLocked();
                Iterator<T> it = this.retainedState.getScopeMetadata().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.e(normalizedScope(((MroScopeMetadata) next).getScope()), normalizedScope(scope)));
                mroScopeMetadata = (MroScopeMetadata) next;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mroScopeMetadata;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.Result$Failure] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.LinkedHashMap, java.util.Map] */
    private final Map<String, MroCartScopeConfigOverride> getScopeConfigOverrides() {
        Object failure;
        Object failure2;
        try {
            kotlin.k kVar = Result.b;
            failure = this.featureFlags.getValue(COMMON_CART_SCOPING_CONFIG);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        String str = (String) failure;
        if (str == null) {
            str = "";
        }
        if (Intrinsics.e(this.cachedScopeConfigFlagValue, str)) {
            return this.cachedScopeConfigOverrides;
        }
        if (StringsKt.T(str)) {
            this.cachedScopeConfigFlagValue = str;
            this.cachedScopeConfigOverrides = p0.c();
            return p0.c();
        }
        try {
            r rVar = t.f32023a;
            rVar.getClass();
            Map<String, MroCartScopeConfigOverride> scopes = ((MroCartScopeFeatureFlagConfig) rVar.b(str, MroCartScopeFeatureFlagConfig.INSTANCE.serializer())).getScopes();
            if (scopes == null) {
                scopes = p0.c();
            }
            failure2 = new LinkedHashMap(o0.a(scopes.size()));
            for (Object obj : scopes.entrySet()) {
                failure2.put(MroCartScope.INSTANCE.configKeyFor((String) ((Map.Entry) obj).getKey()), ((Map.Entry) obj).getValue());
            }
        } catch (Throwable th2) {
            kotlin.k kVar3 = Result.b;
            failure2 = new Result.Failure(th2);
        }
        Throwable thA = Result.a(failure2);
        Object objC = failure2;
        if (thA != null) {
            w.l(TAG, thA);
            objC = p0.c();
        }
        Map<String, MroCartScopeConfigOverride> map = (Map) objC;
        this.cachedScopeConfigFlagValue = str;
        this.cachedScopeConfigOverrides = map;
        return map;
    }

    private final boolean isFoodMultiCartEnabled() {
        return this.mroUtils.isFoodMultiCartEnabled();
    }

    private final boolean isMroCartSessionInternal(String normalizedScope) {
        k kVar = (k) ((in.swiggy.android.repositories.cart.interfaces.f) this.mroPrefetchService.get());
        kVar.getClass();
        normalizedScope.getClass();
        if (kVar.f56775j.contains(normalizedScope)) {
            return true;
        }
        if (getActiveCartServices(normalizedScope).size() >= 2) {
            k kVar2 = (k) ((in.swiggy.android.repositories.cart.interfaces.f) this.mroPrefetchService.get());
            kVar2.getClass();
            kVar2.f56775j.add(normalizedScope);
        }
        k kVar3 = (k) ((in.swiggy.android.repositories.cart.interfaces.f) this.mroPrefetchService.get());
        kVar3.getClass();
        return kVar3.f56775j.contains(normalizedScope);
    }

    private final boolean isMultiCartEnabled(String scope) {
        if (isFoodMultiCartEnabled()) {
            return scope == null || allowsScopedMultiCart(resolveScopeConfig(scope));
        }
        return false;
    }

    public static /* synthetic */ boolean isMultiCartEnabled$default(MroCartService mroCartService, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        return mroCartService.isMultiCartEnabled(str);
    }

    private final MroCartContext normalized(MroCartContext mroCartContext) {
        return mroCartContext.copy(StringsKt.u0(mroCartContext.getRestaurantId()).toString(), normalizedScope(mroCartContext.getScope()));
    }

    private final Map<String, String> normalizedAdditionalContext(Map<String, String> map) {
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!StringsKt.T(key) && !StringsKt.T(value)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if (!linkedHashMap.isEmpty()) {
                return linkedHashMap;
            }
        }
        return null;
    }

    private final String normalizedParentRestaurantId(String str) {
        String string;
        if (str == null || (string = StringsKt.u0(str).toString()) == null || StringsKt.T(string) || string.equals(INELIGIBLE_PARENT_RESTAURANT_ID)) {
            return null;
        }
        return string;
    }

    private final String normalizedScope(String str) {
        return MroCartScope.INSTANCE.normalizeScopeValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void observeDefaultCartService() {
        this.defaultCartService.setOnCartChangedListener(new in.swiggy.android.repositories.cart.interfaces.a() { // from class: in.swiggy.android.repositories.cart.services.MroCartService.observeDefaultCartService.1
            @Override // in.swiggy.android.repositories.cart.interfaces.a
            public void onCartChanged() {
                in.swiggy.android.repositories.cart.interfaces.cart.a cart = MroCartService.this.defaultCartService.getCart();
                if (cart != null && !cart.isEmpty()) {
                    MroCartService mroCartService = MroCartService.this;
                    MroCartContext mroCartContextEffectiveContext$default = MroCartService.effectiveContext$default(mroCartService, mroCartService.defaultCartService, null, 1, null);
                    MroCartService.this.retainLastInteractedContext(mroCartContextEffectiveContext$default);
                    MroCartService mroCartService2 = MroCartService.this;
                    mroCartService2.retainLastInteractedCartMetadata(mroCartContextEffectiveContext$default, mroCartService2.defaultCartService);
                }
                MroCartService.this.emitDefaultCartChange();
            }
        });
        observeFoodCartEvents(new MroCartContext("", null, 2, 0 == true ? 1 : 0), this.defaultCartService);
    }

    private final void observeFoodCartEvents(MroCartContext context, ICartService cartService) {
        if (this.observedFoodCartEventServices.add(cartService)) {
            int i2 = 12;
            int i3 = 11;
            cartService.subscribeToFlushCart().l(new y(new androidx.compose.foundation.y(i2, cartService, this), 9), new y(new in.swiggy.android.mvvm.home.viewmodel.t(i3), 10));
            cartService.subscribeFirstItemAdded().l(new y(new e0(6, this, cartService, context), i3), new y(new in.swiggy.android.mvvm.home.viewmodel.t(i2), 8));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeFoodCartEvents$lambda$0(ICartService iCartService, MroCartService mroCartService, Boolean bool) {
        if (iCartService.getCartType() == CartType.REGULAR) {
            mroCartService.foodCartFlushes.onNext(Unit.f87273a);
        }
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeFoodCartEvents$lambda$2(Throwable th) {
        w.l(TAG, th);
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeFoodCartEvents$lambda$4(MroCartService mroCartService, ICartService iCartService, MroCartContext mroCartContext, MenuItemInCart menuItemInCart) {
        if (menuItemInCart == null) {
            return Unit.f87273a;
        }
        MroCartContext mroCartContextEffectiveContext = mroCartService.effectiveContext(iCartService, mroCartContext);
        mroCartService.retainLastInteractedContext(mroCartContextEffectiveContext);
        mroCartService.retainLastInteractedCartMetadata(mroCartContextEffectiveContext, iCartService);
        mroCartService.firstFoodItemAddedEvents.onNext(new MroFirstItemAddedEvent(mroCartContextEffectiveContext, mroCartContextEffectiveContext.getRestaurantId(), menuItemInCart));
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeFoodCartEvents$lambda$6(Throwable th) {
        w.l(TAG, th);
        return Unit.f87273a;
    }

    private final void observeScopedCartService(final MroCartContext context, final ICartService cartService) {
        cartService.setOnCartChangedListener(new in.swiggy.android.repositories.cart.interfaces.a() { // from class: in.swiggy.android.repositories.cart.services.MroCartService.observeScopedCartService.1
            @Override // in.swiggy.android.repositories.cart.interfaces.a
            public void onCartChanged() {
                MroCartContext mroCartContextEffectiveContext = MroCartService.this.effectiveContext(cartService, context);
                in.swiggy.android.repositories.cart.interfaces.cart.a cart = cartService.getCart();
                if (cart == null || cart.isEmpty()) {
                    MroCartService.this.removeActiveCartContext(context, false);
                } else {
                    MroCartService mroCartService = MroCartService.this;
                    MroCartContext mroCartContext = context;
                    in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = cartService.getCart();
                    mroCartService.addActiveCartContext(mroCartContext, false, cart2 != null ? Long.valueOf(cart2.r()) : null);
                    MroCartService.this.retainLastInteractedContext(mroCartContextEffectiveContext);
                    MroCartService.this.retainLastInteractedCartMetadata(mroCartContextEffectiveContext, cartService);
                }
                MroCartService.this.emitScopedCartChange(mroCartContextEffectiveContext.getScope(), MroCartService.this.hydratingFromDiskServices.remove(cartService));
            }
        });
    }

    private final void persistActiveCartContexts() {
        ArrayList<MroCartContext> arrayListG0;
        Set<MroCartContext> set = this.activeCartContexts;
        set.getClass();
        synchronized (set) {
            try {
                Set<MroCartContext> set2 = this.activeCartContexts;
                set2.getClass();
                Set<MroCartContext> set3 = set2;
                ArrayList arrayList = new ArrayList(b0.q(set3, 10));
                for (MroCartContext mroCartContext : set3) {
                    mroCartContext.getClass();
                    arrayList.add(normalized(mroCartContext));
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!StringsKt.T(((MroCartContext) obj).getRestaurantId())) {
                        arrayList2.add(obj);
                    }
                }
                arrayListG0 = CollectionsKt.G0(CollectionsKt.E0(CollectionsKt.H0(arrayList2)));
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayListG0.isEmpty()) {
            ((in.swiggy.android.repositories.saveablecontexts.c) this.persistentContextService).j(ACTIVE_CART_CONTEXTS_FILE_NAME);
            return;
        }
        ArrayList arrayList3 = new ArrayList(b0.q(arrayListG0, 10));
        for (MroCartContext mroCartContext2 : arrayListG0) {
            arrayList3.add(new MroCartContextRecord(mroCartContext2, getActiveCartCreatedAt(mroCartContext2)));
        }
        ArrayList arrayList4 = new ArrayList(arrayList3);
        ((in.swiggy.android.repositories.saveablecontexts.c) this.persistentContextService).i(new MroCartContextIndex(arrayListG0, arrayList4), ACTIVE_CART_CONTEXTS_FILE_NAME);
    }

    private final void persistRetainedStateLocked() {
        if (this.retainedState.getScopeMetadata().isEmpty() && this.retainedState.getCartAddressId() == null && Intrinsics.e(normalizedScope(this.retainedState.getLastCheckoutScope()), CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE) && this.retainedState.getLastInteractedContext() == null) {
            ((in.swiggy.android.repositories.saveablecontexts.c) this.persistentContextService).j(RETAINED_STATE_FILE_NAME);
            return;
        }
        ((in.swiggy.android.repositories.saveablecontexts.c) this.persistentContextService).i(this.retainedState, RETAINED_STATE_FILE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeActiveCartContext(MroCartContext context, boolean notify) {
        ensureActiveCartContextsLoaded();
        MroCartContext mroCartContextNormalized = normalized(context);
        if (this.activeCartContexts.remove(mroCartContextNormalized)) {
            this.activeCartCreatedAt.remove(mroCartContextNormalized);
            clearLastInteractedContext(mroCartContextNormalized);
            persistActiveCartContexts();
            if (notify) {
                emitScopedCartChange$default(this, mroCartContextNormalized.getScope(), false, 2, null);
            }
        }
    }

    private final in.swiggy.android.tejas.oldapi.models.cart.c resolveCartJourneyCtx(String normalizedScope, Map<String, String> additionalContext) {
        in.swiggy.android.repositories.cart.data.a aVar;
        MroCartEntry mroCartEntry = (MroCartEntry) CollectionsKt.firstOrNull(CollectionsKt.s0(new Comparator() { // from class: in.swiggy.android.repositories.cart.services.MroCartService$resolveCartJourneyCtx$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Long lValueOf = Long.valueOf(((MroCartEntry) t).getCreatedAt());
                if (lValueOf.longValue() <= 0) {
                    lValueOf = null;
                }
                Long lValueOf2 = Long.valueOf(lValueOf != null ? lValueOf.longValue() : System.currentTimeMillis());
                Long lValueOf3 = Long.valueOf(((MroCartEntry) t2).getCreatedAt());
                Long l2 = lValueOf3.longValue() > 0 ? lValueOf3 : null;
                return lValueOf2.compareTo(Long.valueOf(l2 != null ? l2.longValue() : System.currentTimeMillis()));
            }
        }, getActiveCartEntries(normalizedScope)));
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = mroCartEntry != null ? mroCartEntry.getCart() : null;
        in.swiggy.android.repositories.cart.impl.c cVar = cart instanceof in.swiggy.android.repositories.cart.impl.c ? (in.swiggy.android.repositories.cart.impl.c) cart : null;
        in.swiggy.android.tejas.oldapi.models.cart.c cVar2 = (cVar == null || (aVar = cVar.f62754a) == null) ? null : aVar.K;
        if (cVar2 == null && additionalContext == null) {
            return null;
        }
        return new in.swiggy.android.tejas.oldapi.models.cart.c(cVar2 != null ? cVar2.getCartInitializationSource() : null, cVar2 != null ? cVar2.getCartCategoryType() : null, cVar2 != null ? cVar2.getRequestContexts() : null, additionalContext);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    private final MroCartScopeConfig resolveScopeConfig(String scope) {
        int defaultMaxActiveCarts;
        Integer maxActiveCarts;
        String strNormalizedScope = normalizedScope(scope);
        MroCartScope.Companion companion = MroCartScope.INSTANCE;
        MroCartScope mroCartScopeFromScopeValue = companion.fromScopeValue(strNormalizedScope);
        if (mroCartScopeFromScopeValue == null) {
            mroCartScopeFromScopeValue = MroCartScope.MRO;
        }
        MroCartScopeConfigOverride mroCartScopeConfigOverride = getScopeConfigOverrides().get(companion.configKeyFor(strNormalizedScope));
        if (mroCartScopeConfigOverride == null || (maxActiveCarts = mroCartScopeConfigOverride.getMaxActiveCarts()) == null) {
            defaultMaxActiveCarts = mroCartScopeFromScopeValue.getDefaultMaxActiveCarts();
        } else {
            if (maxActiveCarts.intValue() < 1) {
                maxActiveCarts = null;
            }
            if (maxActiveCarts != null) {
                defaultMaxActiveCarts = maxActiveCarts.intValue();
            } else {
                defaultMaxActiveCarts = mroCartScopeFromScopeValue.getDefaultMaxActiveCarts();
            }
        }
        boolean allowsMultiCart = mroCartScopeConfigOverride != null ? mroCartScopeConfigOverride.getAllowsMultiCart() : mroCartScopeFromScopeValue.getDefaultAllowsMultiCart();
        if (defaultMaxActiveCarts > 5) {
            defaultMaxActiveCarts = 5;
        }
        return new MroCartScopeConfig(mroCartScopeFromScopeValue, strNormalizedScope, allowsMultiCart, defaultMaxActiveCarts);
    }

    private final String restaurantIdForReplacement(MroCartEntry mroCartEntry) {
        String string = StringsKt.u0(mroCartEntry.getContext().getRestaurantId()).toString();
        if (!StringsKt.T(string)) {
            return string;
        }
        String strG0 = mroCartEntry.getCart().g0();
        String string2 = strG0 != null ? StringsKt.u0(strG0).toString() : null;
        return string2 == null ? "" : string2;
    }

    private final void retainAdditionalContextMetadata(String scope, Map<String, String> additionalContext) {
        String strNormalizedScope = normalizedScope(scope);
        if (isMultiCartEnabled(strNormalizedScope)) {
            updateRetainedState(new in.swiggy.android.dls.compose.filterchip.dropdown.a(this, strNormalizedScope, additionalContext, 19));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit retainAdditionalContextMetadata$lambda$0(MroCartService mroCartService, String str, Map map, MroRetainedState mroRetainedState) {
        mroRetainedState.getClass();
        mroCartService.updateScopeMetadata(mroRetainedState, str, new in.swiggy.android.orderdetails.viewmodel.account.c(5, mroCartService, map));
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MroScopeMetadata retainAdditionalContextMetadata$lambda$0$0(MroCartService mroCartService, Map map, MroScopeMetadata mroScopeMetadata) {
        mroScopeMetadata.getClass();
        return MroScopeMetadata.copy$default(mroScopeMetadata, null, null, null, null, mroCartService.normalizedAdditionalContext(map), null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, false, null, 4194287, null);
    }

    private final String retainCartSourceIfAllowed(ICartService iCartService, String str) {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        in.swiggy.android.repositories.cart.impl.a aVar = cart instanceof in.swiggy.android.repositories.cart.impl.a ? (in.swiggy.android.repositories.cart.impl.a) cart : null;
        if (aVar == null) {
            return null;
        }
        in.swiggy.android.repositories.cart.data.a aVar2 = aVar.f62754a;
        if (aVar2.s == null && !Intrinsics.e(aVar2.I, Boolean.TRUE)) {
            aVar.f62754a.H = str;
        }
        String str2 = aVar.f62754a.H;
        if (str2 == null || StringsKt.T(str2)) {
            return null;
        }
        return str2;
    }

    private final void retainCartSourceMetadata(String scope, String cartSource) {
        if (cartSource == null || StringsKt.T(cartSource)) {
            cartSource = null;
        }
        String strNormalizedScope = normalizedScope(scope);
        if (isMultiCartEnabled(strNormalizedScope)) {
            updateRetainedState(new f(this, strNormalizedScope, cartSource, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit retainCartSourceMetadata$lambda$1(MroCartService mroCartService, String str, String str2, MroRetainedState mroRetainedState) {
        mroRetainedState.getClass();
        mroCartService.updateScopeMetadata(mroRetainedState, str, new in.swiggy.android.header_widget.c(str2, 6));
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MroScopeMetadata retainCartSourceMetadata$lambda$1$0(String str, MroScopeMetadata mroScopeMetadata) {
        mroScopeMetadata.getClass();
        return MroScopeMetadata.copy$default(mroScopeMetadata, null, null, str, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, false, null, 4194299, null);
    }

    private final void retainLastCheckoutScope(String scope) {
        if (isMultiCartEnabled(scope)) {
            updateRetainedState(new h(this, scope, 5));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit retainLastCheckoutScope$lambda$0(MroCartService mroCartService, String str, MroRetainedState mroRetainedState) {
        mroRetainedState.getClass();
        mroRetainedState.setLastCheckoutScope(mroCartService.normalizedScope(str));
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retainLastInteractedCartMetadata(MroCartContext context, ICartService cartService) {
        MroCartContext mroCartContextNormalized = normalized(context);
        if (isMultiCartEnabled(mroCartContextNormalized.getScope())) {
            updateRetainedState(new androidx.compose.foundation.text.selection.a(this, mroCartContextNormalized, shouldRefreshPage(cartService), additionalContext(cartService)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit retainLastInteractedCartMetadata$lambda$0(MroCartService mroCartService, MroCartContext mroCartContext, boolean z, Map map, MroRetainedState mroRetainedState) {
        mroRetainedState.getClass();
        mroCartService.updateScopeMetadata(mroRetainedState, mroCartContext.getScope(), new androidx.activity.compose.h(z, map, 3));
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MroScopeMetadata retainLastInteractedCartMetadata$lambda$0$0(boolean z, Map map, MroScopeMetadata mroScopeMetadata) {
        mroScopeMetadata.getClass();
        return MroScopeMetadata.copy$default(mroScopeMetadata, null, null, null, Boolean.valueOf(z), map == null ? mroScopeMetadata.getAdditionalContext() : map, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, false, null, 4194279, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retainLastInteractedContext(MroCartContext context) {
        MroCartContext mroCartContextNormalized = normalized(context);
        if (isMultiCartEnabled(mroCartContextNormalized.getScope()) && !StringsKt.T(mroCartContextNormalized.getRestaurantId())) {
            updateRetainedState(new in.swiggy.android.nux.login.b(mroCartContextNormalized, 14));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit retainLastInteractedContext$lambda$0(MroCartContext mroCartContext, MroRetainedState mroRetainedState) {
        mroRetainedState.getClass();
        mroRetainedState.setLastInteractedContext(mroCartContext);
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit retainParentCartMetadata$lambda$0(MroParentCartMetadata mroParentCartMetadata, MroCartService mroCartService, String str, MroRetainedState mroRetainedState) {
        mroRetainedState.getClass();
        mroRetainedState.setCartAddressId(mroParentCartMetadata.getCartAddressId());
        mroCartService.updateScopeMetadata(mroRetainedState, str, new in.swiggy.android.nux.login.b(mroParentCartMetadata, 15));
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MroScopeMetadata retainParentCartMetadata$lambda$0$0(MroParentCartMetadata mroParentCartMetadata, MroScopeMetadata mroScopeMetadata) {
        mroScopeMetadata.getClass();
        String cartId = mroParentCartMetadata.getCartId();
        String str = (cartId == null || StringsKt.T(cartId)) ? null : cartId;
        String cartType = mroParentCartMetadata.getCartType();
        if (StringsKt.T(cartType)) {
            cartType = null;
        }
        if (cartType == null) {
            cartType = "REGULAR";
        }
        String str2 = cartType;
        String originalCartId = mroParentCartMetadata.getOriginalCartId();
        String str3 = (originalCartId == null || StringsKt.T(originalCartId)) ? null : originalCartId;
        List<String> selectedRxIds = mroParentCartMetadata.getSelectedRxIds();
        List<String> list = (selectedRxIds == null || selectedRxIds.isEmpty()) ? null : selectedRxIds;
        String couponCode = mroParentCartMetadata.getCouponCode();
        return MroScopeMetadata.copy$default(mroScopeMetadata, null, null, null, null, null, null, str, str2, str3, list, (couponCode == null || StringsKt.T(couponCode)) ? null : couponCode, mroParentCartMetadata.getCartUpdateCouponRequest(), mroParentCartMetadata.getCartSavedPreferences(), mroParentCartMetadata.isIncognitoCart(), mroParentCartMetadata.getTipDetails(), mroParentCartMetadata.getSelectedDeliveryInstructions(), mroParentCartMetadata.getCartJourneyCtx(), mroParentCartMetadata.isCouponValid(), mroParentCartMetadata.getDiscountMessage(), mroParentCartMetadata.getDiscountMessageType(), mroParentCartMetadata.getAddressNudgeCheck(), mroParentCartMetadata.getAdsCartVoucherCrossSellWidget(), 63, null);
    }

    private final void retainReviewedCartId(String scope, String reviewedCartId) {
        if (reviewedCartId != null) {
            if (StringsKt.T(reviewedCartId)) {
                reviewedCartId = null;
            }
            if (reviewedCartId == null) {
                return;
            }
            String strNormalizedScope = normalizedScope(scope);
            if (isMultiCartEnabled(strNormalizedScope)) {
                updateRetainedState(new f(this, strNormalizedScope, reviewedCartId, 1));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit retainReviewedCartId$lambda$1(MroCartService mroCartService, String str, String str2, MroRetainedState mroRetainedState) {
        mroRetainedState.getClass();
        mroCartService.updateScopeMetadata(mroRetainedState, str, new in.swiggy.android.header_widget.c(str2, 4));
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MroScopeMetadata retainReviewedCartId$lambda$1$0(String str, MroScopeMetadata mroScopeMetadata) {
        mroScopeMetadata.getClass();
        return MroScopeMetadata.copy$default(mroScopeMetadata, null, str, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, false, null, 4194301, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit retainSelectedRestaurantIds$lambda$0(MroCartService mroCartService, String str, List list, MroRetainedState mroRetainedState) {
        mroRetainedState.getClass();
        mroCartService.updateScopeMetadata(mroRetainedState, str, new u(list, 4));
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MroScopeMetadata retainSelectedRestaurantIds$lambda$0$0(List list, MroScopeMetadata mroScopeMetadata) {
        mroScopeMetadata.getClass();
        return MroScopeMetadata.copy$default(mroScopeMetadata, null, null, null, null, null, null, null, null, null, list, null, null, null, false, null, null, null, null, null, null, false, null, 4193791, null);
    }

    private final void retainShouldRefreshPageMetadata(String scope, boolean shouldRefreshPage) {
        String strNormalizedScope = normalizedScope(scope);
        if (isMultiCartEnabled(strNormalizedScope)) {
            updateRetainedState(new s(this, strNormalizedScope, shouldRefreshPage));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit retainShouldRefreshPageMetadata$lambda$0(MroCartService mroCartService, String str, boolean z, MroRetainedState mroRetainedState) {
        mroRetainedState.getClass();
        mroCartService.updateScopeMetadata(mroRetainedState, str, new androidx.compose.foundation.k(z, 8));
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MroScopeMetadata retainShouldRefreshPageMetadata$lambda$0$0(boolean z, MroScopeMetadata mroScopeMetadata) {
        mroScopeMetadata.getClass();
        return MroScopeMetadata.copy$default(mroScopeMetadata, null, null, null, Boolean.valueOf(z), null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, false, null, 4194295, null);
    }

    private final void retainSubscriptionPlanIdMetadata(String scope, int subscriptionPlanId) {
        String strNormalizedScope = normalizedScope(scope);
        if (isMultiCartEnabled(strNormalizedScope)) {
            updateRetainedState(new g2(this, strNormalizedScope, subscriptionPlanId, 12));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit retainSubscriptionPlanIdMetadata$lambda$0(MroCartService mroCartService, String str, int i2, MroRetainedState mroRetainedState) {
        mroRetainedState.getClass();
        mroCartService.updateScopeMetadata(mroRetainedState, str, new in.swiggy.android.cappingsdk.data.dao.b(i2, 6));
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MroScopeMetadata retainSubscriptionPlanIdMetadata$lambda$0$0(int i2, MroScopeMetadata mroScopeMetadata) {
        mroScopeMetadata.getClass();
        Integer numValueOf = Integer.valueOf(i2);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        return MroScopeMetadata.copy$default(mroScopeMetadata, null, null, null, null, null, numValueOf, null, null, null, null, null, null, null, false, null, null, null, null, null, null, false, null, 4194271, null);
    }

    private final String reviewedCartId(ICartService iCartService) {
        v0 v0VarJ0;
        String str;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        if (cart == null || (v0VarJ0 = cart.j0()) == null || (str = v0VarJ0.cartId) == null || StringsKt.T(str)) {
            return null;
        }
        return str;
    }

    private final void saveFoodCart(ICartService iCartService) {
        if (iCartService instanceof CartService) {
            ((CartService) iCartService).saveDefaultCart();
        } else {
            iCartService.save();
        }
    }

    private final void setAdditionalContext(ICartService iCartService, Map<String, String> map) {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        in.swiggy.android.repositories.cart.impl.a aVar = cart instanceof in.swiggy.android.repositories.cart.impl.a ? (in.swiggy.android.repositories.cart.impl.a) cart : null;
        if (aVar == null) {
            return;
        }
        Map<String, String> mapNormalizedAdditionalContext = normalizedAdditionalContext(map);
        in.swiggy.android.repositories.cart.data.a aVar2 = aVar.f62754a;
        in.swiggy.android.tejas.oldapi.models.cart.c cVar = aVar2.K;
        if (cVar == null && mapNormalizedAdditionalContext == null) {
            return;
        }
        if (cVar == null) {
            aVar2.K = new in.swiggy.android.tejas.oldapi.models.cart.c(0);
        }
        aVar.f62754a.K.f(mapNormalizedAdditionalContext);
        iCartService.save();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final org.reactivestreams.a subscribeCartChangesForScope$lambda$0(MroCartService mroCartService, String str, boolean z) {
        io.reactivex.internal.operators.flowable.z zVar;
        String strNormalizedScope = mroCartService.normalizedScope(str);
        int i2 = 2;
        int i3 = 0;
        if (mroCartService.isMultiCartEnabled(strNormalizedScope)) {
            io.reactivex.processors.b bVar = mroCartService.scopedCartChanges;
            bVar.getClass();
            zVar = new io.reactivex.internal.operators.flowable.z(new c0(new io.reactivex.internal.operators.flowable.e0(bVar, i3), new in.swiggy.android.payment.services.eligibility.a(new in.swiggy.android.header_widget.c(strNormalizedScope, 5), 18), i2), new in.swiggy.android.payment.services.eligibility.a(new h(mroCartService, strNormalizedScope, i2), 19));
        } else {
            io.reactivex.processors.b bVar2 = mroCartService.defaultCartChanges;
            bVar2.getClass();
            zVar = new io.reactivex.internal.operators.flowable.z(new io.reactivex.internal.operators.flowable.e0(bVar2, i3), new in.swiggy.android.payment.services.eligibility.a(new h(mroCartService, strNormalizedScope, 3), 20));
        }
        if (!z) {
            return zVar;
        }
        MroCartScopeSnapshot mroCartScopeSnapshotBuildCartScopeSnapshot = mroCartService.buildCartScopeSnapshot(strNormalizedScope);
        io.reactivex.internal.functions.d.b(mroCartScopeSnapshotBuildCartScopeSnapshot, "value is null");
        return io.reactivex.d.d(io.reactivex.d.h(mroCartScopeSnapshotBuildCartScopeSnapshot), zVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean subscribeCartChangesForScope$lambda$0$0(String str, String str2) {
        str2.getClass();
        return Intrinsics.e(str2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean subscribeCartChangesForScope$lambda$0$1(Function1 function1, Object obj) {
        obj.getClass();
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MroCartScopeSnapshot subscribeCartChangesForScope$lambda$0$2(MroCartService mroCartService, String str, String str2) {
        str2.getClass();
        return mroCartService.buildCartScopeSnapshot(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MroCartScopeSnapshot subscribeCartChangesForScope$lambda$0$3(Function1 function1, Object obj) {
        obj.getClass();
        return (MroCartScopeSnapshot) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MroCartScopeSnapshot subscribeCartChangesForScope$lambda$0$4(MroCartService mroCartService, String str, Unit unit) {
        unit.getClass();
        return mroCartService.buildCartScopeSnapshot(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MroCartScopeSnapshot subscribeCartChangesForScope$lambda$0$5(Function1 function1, Object obj) {
        obj.getClass();
        return (MroCartScopeSnapshot) function1.invoke(obj);
    }

    private final int subscriptionPlanId(ICartService iCartService) {
        in.swiggy.android.repositories.cart.data.a aVar;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        in.swiggy.android.repositories.cart.impl.a aVar2 = cart instanceof in.swiggy.android.repositories.cart.impl.a ? (in.swiggy.android.repositories.cart.impl.a) cart : null;
        if (aVar2 == null || (aVar = aVar2.f62754a) == null) {
            return 0;
        }
        return aVar.t;
    }

    private final void syncDefaultCartSourceForScope(String scope) {
        if (Intrinsics.e(getRetainedLastCheckoutScope(), scope)) {
            retainCartSourceMetadata(scope, cartSource(this.defaultCartService));
        }
    }

    private final void syncDefaultReviewedCartIdForScope(String scope) {
        String strReviewedCartId = reviewedCartId(this.defaultCartService);
        if (strReviewedCartId != null && Intrinsics.e(getRetainedLastCheckoutScope(), scope)) {
            retainReviewedCartId(scope, strReviewedCartId);
        }
    }

    private final void syncScopeAdditionalContext(MroCartContext context, ICartService cartService) {
        String strNormalizedScope = normalizedScope(context.getScope());
        MroScopeMetadata retainedScopeMetadata = getRetainedScopeMetadata(strNormalizedScope);
        Map<String, String> additionalContext = retainedScopeMetadata != null ? retainedScopeMetadata.getAdditionalContext() : null;
        if (additionalContext != null) {
            setAdditionalContext(cartService, additionalContext);
            return;
        }
        Map<String, String> mapAdditionalContext = additionalContext(cartService);
        if (mapAdditionalContext != null) {
            retainAdditionalContextMetadata(strNormalizedScope, mapAdditionalContext);
        }
    }

    private final boolean updateDeliveryAddress(ICartService iCartService, Address address) {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        if (cart == null) {
            return false;
        }
        cart.t(copyForCart(address));
        iCartService.save();
        return true;
    }

    private final void updateGlobalAddressId(String cartAddressId) {
        synchronized (this.retainedStateLock) {
            ensureRetainedStateLoadedLocked();
            this.retainedState.setCartAddressId(cartAddressId);
            persistRetainedStateLocked();
        }
    }

    private final void updateRetainedState(Function1<? super MroRetainedState, Unit> update) {
        synchronized (this.retainedStateLock) {
            ensureRetainedStateLoadedLocked();
            update.invoke(this.retainedState);
            persistRetainedStateLocked();
        }
    }

    private final void updateScopeMetadata(MroRetainedState mroRetainedState, String str, Function1<? super MroScopeMetadata, MroScopeMetadata> function1) {
        Object next;
        String strNormalizedScope = normalizedScope(str);
        Iterator<T> it = mroRetainedState.getScopeMetadata().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(normalizedScope(((MroScopeMetadata) next).getScope()), strNormalizedScope));
        MroScopeMetadata mroScopeMetadata = (MroScopeMetadata) next;
        if (mroScopeMetadata == null) {
            mroScopeMetadata = new MroScopeMetadata(strNormalizedScope, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, false, null, 4194302, null);
        }
        f0.A(mroRetainedState.getScopeMetadata(), new h(this, strNormalizedScope, 1));
        mroRetainedState.getScopeMetadata().add(MroScopeMetadata.copy$default((MroScopeMetadata) function1.invoke(mroScopeMetadata), strNormalizedScope, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, false, null, 4194302, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateScopeMetadata$lambda$1(MroCartService mroCartService, String str, MroScopeMetadata mroScopeMetadata) {
        mroScopeMetadata.getClass();
        return Intrinsics.e(mroCartService.normalizedScope(mroScopeMetadata.getScope()), str);
    }

    @Override // in.swiggy.android.repositories.cart.services.IInstamartCartOperationsService
    public void addInstamartCartData(GetIMCartData data) {
        in.swiggy.android.repositories.cart.impl.b bVar = (in.swiggy.android.repositories.cart.impl.b) this.defaultCartService.getInstamartCart();
        bVar.getClass();
        if (data != null) {
            bVar.f62767d = in.swiggy.android.nux.fragments.b.N(data);
            bVar.f62769f = in.swiggy.android.nux.fragments.b.G(data);
            bVar.b(data);
            bVar.a("addInstamartCartData");
            Collection<LocalInstamartItem> collectionValues = in.swiggy.android.nux.fragments.b.K(data).values();
            collectionValues.getClass();
            for (LocalInstamartItem localInstamartItem : collectionValues) {
                bVar.f62765a.put(localInstamartItem.getItemId(), localInstamartItem);
            }
            bVar.f62776m.onNext(Unit.f87273a);
            Collection<LocalInstamartItem> collectionValues2 = bVar.f62765a.values();
            collectionValues2.getClass();
            for (LocalInstamartItem localInstamartItem2 : collectionValues2) {
                localInstamartItem2.getClass();
                bVar.f62775l.onNext(localInstamartItem2);
            }
            bVar.c();
        }
    }

    @Override // in.swiggy.android.repositories.cart.services.IMroCartService
    public void clearAll(String scope) {
        if (!isMultiCartEnabled(scope)) {
            clearCartService$default(this, this.defaultCartService, false, 2, null);
            emitDefaultCartChange();
            return;
        }
        if (scope == null) {
            clearCartService$default(this, this.defaultCartService, false, 2, null);
            clearAllRetainedMetadata();
            emitDefaultCartChange();
        } else {
            clearRetainedMetadata(normalizedScope(scope));
        }
        List<MroCartContext> activeContexts = getActiveContexts(scope);
        ArrayList arrayList = new ArrayList(b0.q(activeContexts, 10));
        Iterator<T> it = activeContexts.iterator();
        while (it.hasNext()) {
            arrayList.add(normalizedScope(((MroCartContext) it.next()).getScope()));
        }
        Set setI0 = CollectionsKt.I0(arrayList);
        Iterator<T> it2 = activeContexts.iterator();
        while (it2.hasNext()) {
            clearCartInternal((MroCartContext) it2.next(), false);
        }
        if (scope != null) {
            emitScopedCartChange$default(this, normalizedScope(scope), false, 2, null);
            return;
        }
        Iterator it3 = setI0.iterator();
        while (it3.hasNext()) {
            emitScopedCartChange$default(this, (String) it3.next(), false, 2, null);
        }
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartOperationsService
    public void clearAllFoodCarts(@NotNull String scope) {
        scope.getClass();
        clearAll(scope);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartOperationsService
    public void clearAllFoodCartsForAllScopes() {
        clearAll(null);
    }

    @Override // in.swiggy.android.repositories.cart.services.IMroCartService
    public void clearCart(@NotNull MroCartContext context) {
        context.getClass();
        clearCartInternal(context, true);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartOperationsService
    public void clearDineoutCart() {
        this.defaultCartService.wipeDineoutCart();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartOperationsService
    public void clearFoodCart(@NotNull MroCartContext context) {
        context.getClass();
        clearCart(context);
    }

    @Override // in.swiggy.android.repositories.cart.services.IInstamartCartOperationsService
    public void clearInstamartCart() {
        this.defaultCartService.wipeIMCart();
    }

    @Override // in.swiggy.android.repositories.cart.services.IMroCartService
    public boolean clearSiblingRestaurantCartsForMro(@NotNull MroCartContext context, String parentRestaurantId) {
        context.getClass();
        MroCartContext mroCartContextNormalized = normalized(context);
        String strNormalizedParentRestaurantId = normalizedParentRestaurantId(parentRestaurantId);
        if (StringsKt.T(mroCartContextNormalized.getRestaurantId()) || strNormalizedParentRestaurantId == null || !isMultiCartEnabled(mroCartContextNormalized.getScope())) {
            return false;
        }
        List<MroCartEntry> activeCartEntries = getActiveCartEntries(mroCartContextNormalized.getScope());
        ArrayList arrayList = new ArrayList();
        for (Object obj : activeCartEntries) {
            MroCartEntry mroCartEntry = (MroCartEntry) obj;
            if (!mroCartEntry.getCart().isEmpty() && !Intrinsics.e(restaurantIdForReplacement(mroCartEntry), mroCartContextNormalized.getRestaurantId()) && Intrinsics.e(normalizedParentRestaurantId(mroCartEntry.getCart().E()), strNormalizedParentRestaurantId)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            clearCart(((MroCartEntry) it.next()).getContext());
        }
        return !arrayList.isEmpty();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartOperationsService
    public void clearStaleFoodCartDeliveryAddress(String currentAddressId) {
        String globalAddressId = getGlobalAddressId();
        String str = null;
        if (globalAddressId == null || StringsKt.T(globalAddressId)) {
            globalAddressId = null;
        }
        if (currentAddressId != null && !StringsKt.T(currentAddressId)) {
            str = currentAddressId;
        }
        if (isFoodMultiCartEnabled()) {
            boolean zE = Intrinsics.e(globalAddressId, str);
            updateGlobalAddressId(currentAddressId);
            if (!zE) {
                ((k) ((in.swiggy.android.repositories.cart.interfaces.f) this.mroPrefetchService.get())).b();
            }
        }
        List<ICartService> foodCartDeliveryAddressTargets = getFoodCartDeliveryAddressTargets();
        ArrayList arrayList = new ArrayList();
        for (Object obj : foodCartDeliveryAddressTargets) {
            if (clearStaleDeliveryAddress((ICartService) obj, currentAddressId)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        emitCartChangesForServices(arrayList);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartOperationsService
    public boolean copyToDefaultCartService(@NotNull ICartService cartServiceToLaunch) {
        String scope;
        Object failure;
        Map<String, String> mapAdditionalContext;
        Integer subscriptionPlanId;
        cartServiceToLaunch.getClass();
        MroCartContext mroCartContextFindContextForCartService = findContextForCartService(cartServiceToLaunch);
        if (mroCartContextFindContextForCartService == null || (scope = mroCartContextFindContextForCartService.getScope()) == null) {
            scope = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        if (cartServiceToLaunch == this.defaultCartService) {
            retainLastInteractedContext(effectiveContext(cartServiceToLaunch, mroCartContextFindContextForCartService));
            retainLastCheckoutScope(scope);
            retainReviewedCartId(scope, reviewedCartId(cartServiceToLaunch));
            retainCartSourceMetadata(scope, cartSource(cartServiceToLaunch));
            retainShouldRefreshPageMetadata(scope, shouldRefreshPage(cartServiceToLaunch));
            retainAdditionalContextMetadata(scope, additionalContext(cartServiceToLaunch));
            retainSubscriptionPlanIdMetadata(scope, subscriptionPlanId(cartServiceToLaunch));
            return true;
        }
        try {
            kotlin.k kVar = Result.b;
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = cartServiceToLaunch.getCart();
            in.swiggy.android.repositories.cart.impl.a aVar = cart instanceof in.swiggy.android.repositories.cart.impl.a ? (in.swiggy.android.repositories.cart.impl.a) cart : null;
            if (aVar == null) {
                return false;
            }
            in.swiggy.android.repositories.cart.data.a aVar2 = (in.swiggy.android.repositories.cart.data.a) m.t().a(m.t().c(aVar.f62754a), in.swiggy.android.repositories.cart.data.a.class);
            this.defaultCartService.switchCart(CartType.REGULAR);
            this.defaultCartService.wipe();
            in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = this.defaultCartService.getCart();
            in.swiggy.android.repositories.cart.impl.a aVar3 = cart2 instanceof in.swiggy.android.repositories.cart.impl.a ? (in.swiggy.android.repositories.cart.impl.a) cart2 : null;
            if (aVar3 == null) {
                return false;
            }
            aVar3.f62754a = aVar2;
            MroScopeMetadata retainedScopeMetadata = getRetainedScopeMetadata(scope);
            if (retainedScopeMetadata == null || (mapAdditionalContext = retainedScopeMetadata.getAdditionalContext()) == null) {
                mapAdditionalContext = additionalContext(cartServiceToLaunch);
            }
            MroScopeMetadata retainedScopeMetadata2 = getRetainedScopeMetadata(scope);
            int iSubscriptionPlanId = (retainedScopeMetadata2 == null || (subscriptionPlanId = retainedScopeMetadata2.getSubscriptionPlanId()) == null) ? subscriptionPlanId(cartServiceToLaunch) : subscriptionPlanId.intValue();
            in.swiggy.android.repositories.cart.data.a aVar4 = aVar3.f62754a;
            if (aVar4.K == null) {
                aVar4.K = new in.swiggy.android.tejas.oldapi.models.cart.c();
            }
            aVar3.f62754a.K.f(mapAdditionalContext);
            aVar3.f62754a.t = iSubscriptionPlanId;
            aVar3.F0();
            this.defaultCartService.save();
            retainLastInteractedContext(effectiveContext(cartServiceToLaunch, mroCartContextFindContextForCartService));
            retainLastCheckoutScope(scope);
            retainReviewedCartId(scope, reviewedCartId(cartServiceToLaunch));
            retainCartSourceMetadata(scope, cartSource(cartServiceToLaunch));
            retainShouldRefreshPageMetadata(scope, shouldRefreshPage(cartServiceToLaunch));
            retainAdditionalContextMetadata(scope, mapAdditionalContext);
            retainSubscriptionPlanIdMetadata(scope, iSubscriptionPlanId);
            failure = Boolean.TRUE;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            w.l(TAG, thA);
            failure = Boolean.FALSE;
        }
        return ((Boolean) failure).booleanValue();
    }

    @Override // in.swiggy.android.repositories.cart.services.IMroCartService
    @NotNull
    public List<MroCartEntry> getActiveCartEntries(String scope) {
        MroCartEntry mroCartEntry;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        List<MroCartEntry> listC = null;
        if (!isMultiCartEnabled(scope)) {
            String strNormalizedScope = normalizedScope(scope);
            if (MroCartScope.INSTANCE.fromScopeValue(strNormalizedScope) == MroCartScope.IRCTC && (cart = this.defaultCartService.getCart()) != null) {
                cart.l0(Boolean.TRUE);
            }
            in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = this.defaultCartService.getCart();
            if (cart2 != null) {
                in.swiggy.android.repositories.cart.interfaces.cart.a aVar = !cart2.isEmpty() ? cart2 : null;
                if (aVar != null) {
                    String strG0 = aVar.g0();
                    strG0.getClass();
                    listC = z.c(new MroCartEntry(new MroCartContext(strG0, strNormalizedScope), this.defaultCartService, aVar, 0L, 8, null));
                }
            }
            return listC == null ? EmptyList.f87280a : listC;
        }
        List<MroCartContext> activeContexts = getActiveContexts(scope);
        ArrayList arrayList = new ArrayList();
        for (MroCartContext mroCartContext : activeContexts) {
            ICartService cartService = getCartService(mroCartContext);
            in.swiggy.android.repositories.cart.interfaces.cart.a cart3 = cartService.getCart();
            if (cart3 == null) {
                mroCartEntry = null;
            } else if (cart3.isEmpty()) {
                removeActiveCartContext(mroCartContext, false);
                mroCartEntry = null;
            } else {
                mroCartEntry = new MroCartEntry(mroCartContext, cartService, cart3, getActiveCartCreatedAt(mroCartContext));
            }
            if (mroCartEntry != null) {
                arrayList.add(mroCartEntry);
            }
        }
        return arrayList;
    }

    @Override // in.swiggy.android.repositories.cart.services.IMroCartService
    @NotNull
    public List<ICartService> getActiveCartServices(String scope) {
        ArrayList arrayList;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        if (!isMultiCartEnabled(scope)) {
            return z.c(this.defaultCartService);
        }
        ensureActiveCartContextsLoaded();
        List<MroCartContext> activeContexts = getActiveContexts(scope);
        synchronized (this.scopedCartServices) {
            try {
                arrayList = new ArrayList();
                for (MroCartContext mroCartContext : activeContexts) {
                    ICartService iCartServiceCreateScopedCartService = this.scopedCartServices.get(mroCartContext);
                    if (iCartServiceCreateScopedCartService == null) {
                        iCartServiceCreateScopedCartService = createScopedCartService(mroCartContext, true);
                    }
                    in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = iCartServiceCreateScopedCartService.getCart();
                    if (cart2 == null || cart2.isEmpty()) {
                        iCartServiceCreateScopedCartService = null;
                    }
                    if (iCartServiceCreateScopedCartService != null) {
                        arrayList.add(iCartServiceCreateScopedCartService);
                    }
                }
                for (MroCartContext mroCartContext2 : activeContexts) {
                    ICartService iCartService = this.scopedCartServices.get(mroCartContext2);
                    if (iCartService == null || (cart = iCartService.getCart()) == null || cart.isEmpty()) {
                        removeActiveCartContext(mroCartContext2, false);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    @Override // in.swiggy.android.repositories.cart.services.IMroCartService
    public Map<String, String> getAdditionalContext(@NotNull MroCartContext context) {
        context.getClass();
        if (!isMultiCartEnabled(context.getScope())) {
            return additionalContext(this.defaultCartService);
        }
        MroCartContext mroCartContextNormalized = normalized(context);
        String scope = mroCartContextNormalized.getScope();
        MroScopeMetadata retainedScopeMetadata = getRetainedScopeMetadata(scope);
        Map<String, String> additionalContext = retainedScopeMetadata != null ? retainedScopeMetadata.getAdditionalContext() : null;
        if (additionalContext != null) {
            return additionalContext;
        }
        ICartService iCartService = this.scopedCartServices.get(mroCartContextNormalized);
        Map<String, String> mapAdditionalContext = iCartService != null ? additionalContext(iCartService) : null;
        if (mapAdditionalContext != null) {
            retainAdditionalContextMetadata(scope, mapAdditionalContext);
        }
        return mapAdditionalContext;
    }

    @Override // in.swiggy.android.repositories.cart.services.IFoodCartMetadataService
    public String getCartAddressId(@NotNull String scope) {
        scope.getClass();
        return !isMultiCartEnabled(scope) ? cartAddressId(this.defaultCartService) : getGlobalAddressId();
    }

    @Override // in.swiggy.android.repositories.cart.services.IMroCartService
    public MroCartEntry getCartLimitReplacementEntry(@NotNull MroCartContext context) {
        context.getClass();
        MroCartContext mroCartContextNormalized = normalized(context);
        if (!StringsKt.T(mroCartContextNormalized.getRestaurantId()) && isMultiCartEnabled(mroCartContextNormalized.getScope())) {
            MroCartScopeConfig mroCartScopeConfigResolveScopeConfig = resolveScopeConfig(mroCartContextNormalized.getScope());
            List<MroCartEntry> activeCartEntries = getActiveCartEntries(mroCartContextNormalized.getScope());
            List<MroCartEntry> list = activeCartEntries;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.e(normalized(((MroCartEntry) it.next()).getContext()).getRestaurantId(), mroCartContextNormalized.getRestaurantId())) {
                        return null;
                    }
                }
            }
            if (activeCartEntries.size() < mroCartScopeConfigResolveScopeConfig.getMaxActiveCarts()) {
                activeCartEntries = null;
            }
            if (activeCartEntries != null) {
                return (MroCartEntry) CollectionsKt.firstOrNull(activeCartEntries);
            }
        }
        return null;
    }

    @Override // in.swiggy.android.repositories.cart.services.IMroCartService
    @NotNull
    public ICartService getCartService(@NotNull MroCartContext context) {
        ICartService iCartServiceCreateScopedCartService;
        context.getClass();
        if (!isMultiCartEnabled(context.getScope()) || StringsKt.T(context.getRestaurantId())) {
            return this.defaultCartService;
        }
        MroCartContext mroCartContextNormalized = normalized(context);
        ICartService iCartService = this.scopedCartServices.get(mroCartContextNormalized);
        if (iCartService != null) {
            return iCartService;
        }
        ensureActiveCartContextsLoaded();
        synchronized (this.scopedCartServices) {
            iCartServiceCreateScopedCartService = this.scopedCartServices.get(mroCartContextNormalized);
            if (iCartServiceCreateScopedCartService == null) {
                iCartServiceCreateScopedCartService = createScopedCartService(mroCartContextNormalized, this.activeCartContexts.contains(mroCartContextNormalized));
            }
        }
        return iCartServiceCreateScopedCartService;
    }

    @Override // in.swiggy.android.repositories.cart.services.IFoodCartMetadataService
    public String getCartSource(@NotNull String scope) {
        scope.getClass();
        if (!isMultiCartEnabled(scope)) {
            return cartSource(this.defaultCartService);
        }
        String strNormalizedScope = normalizedScope(scope);
        syncDefaultCartSourceForScope(strNormalizedScope);
        MroScopeMetadata retainedScopeMetadata = getRetainedScopeMetadata(strNormalizedScope);
        if (retainedScopeMetadata != null) {
            return retainedScopeMetadata.getCartSource();
        }
        return null;
    }

    @Override // in.swiggy.android.repositories.cart.services.IInstamartCartOperationsService
    @NotNull
    public in.swiggy.android.repositories.cart.interfaces.cart.c getInstamartCart() {
        in.swiggy.android.repositories.cart.interfaces.cart.c instamartCart = this.defaultCartService.getInstamartCart();
        instamartCart.getClass();
        return instamartCart;
    }

    @Override // in.swiggy.android.repositories.cart.services.IInstamartCartOperationsService
    @NotNull
    public String getInstamartCartStoreId() {
        return ((in.swiggy.android.repositories.cart.impl.b) this.defaultCartService.getInstamartCart()).f62768e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.repositories.cart.services.IFoodCartMetadataService
    public MroCartContext getLastInteractedCartContext(String scope) {
        String str = null;
        Object[] objArr = 0;
        if (!isMultiCartEnabled(scope)) {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = this.defaultCartService.getCart();
            if (cart != null) {
                if (cart.isEmpty()) {
                    cart = null;
                }
                if (cart != null) {
                    String strG0 = cart.g0();
                    strG0.getClass();
                    return new MroCartContext(strG0, str, 2, objArr == true ? 1 : 0);
                }
            }
            return null;
        }
        String strNormalizedScope = scope != null ? normalizedScope(scope) : null;
        MroCartContext retainedLastInteractedContext = getRetainedLastInteractedContext();
        if (retainedLastInteractedContext != null) {
            if (strNormalizedScope != null && !Intrinsics.e(retainedLastInteractedContext.getScope(), strNormalizedScope)) {
                retainedLastInteractedContext = null;
            }
            if (retainedLastInteractedContext != null) {
                ensureActiveCartContextsLoaded();
                if (this.activeCartContexts.contains(retainedLastInteractedContext)) {
                    return retainedLastInteractedContext;
                }
            }
        }
        return null;
    }

    @Override // in.swiggy.android.repositories.cart.services.IFoodCartMetadataService
    public MroParentCartMetadata getParentCartMetadata(@NotNull String scope) {
        String strNormalizedScope;
        MroScopeMetadata retainedScopeMetadata;
        scope.getClass();
        if (isMultiCartEnabled(scope) && (retainedScopeMetadata = getRetainedScopeMetadata((strNormalizedScope = normalizedScope(scope)))) != null) {
            return new MroParentCartMetadata(getGlobalAddressId(), retainedScopeMetadata.getCartId(), retainedScopeMetadata.getCartType(), retainedScopeMetadata.getOriginalCartId(), retainedScopeMetadata.getSelectedRxIds(), retainedScopeMetadata.getCouponCode(), retainedScopeMetadata.getCartUpdateCouponRequest(), retainedScopeMetadata.getCartSavedPreferences(), retainedScopeMetadata.isIncognitoCart(), retainedScopeMetadata.getTipDetails(), retainedScopeMetadata.getSelectedDeliveryInstructions(), resolveCartJourneyCtx(strNormalizedScope, retainedScopeMetadata.getAdditionalContext()), retainedScopeMetadata.isCouponValid(), retainedScopeMetadata.getDiscountMessage(), retainedScopeMetadata.getDiscountMessageType(), retainedScopeMetadata.getAddressNudgeCheck(), retainedScopeMetadata.getAdsCartVoucherCrossSellWidget());
        }
        return null;
    }

    @Override // in.swiggy.android.repositories.cart.services.IFoodCartMetadataService
    public String getReviewedFoodCartId(@NotNull String scope) {
        scope.getClass();
        if (!isMultiCartEnabled(scope)) {
            return reviewedCartId(this.defaultCartService);
        }
        String strNormalizedScope = normalizedScope(scope);
        syncDefaultReviewedCartIdForScope(strNormalizedScope);
        MroScopeMetadata retainedScopeMetadata = getRetainedScopeMetadata(strNormalizedScope);
        if (retainedScopeMetadata != null) {
            return retainedScopeMetadata.getReviewedCartId();
        }
        return null;
    }

    @Override // in.swiggy.android.repositories.cart.services.IMroCartService
    @NotNull
    public MroCartScopeConfig getScopeConfig(@NotNull String scope) {
        scope.getClass();
        return resolveScopeConfig(scope);
    }

    @Override // in.swiggy.android.repositories.cart.services.IFoodCartMetadataService
    public List<String> getSelectedRestaurantIds(@NotNull String scope) {
        MroScopeMetadata retainedScopeMetadata;
        List<String> selectedRxIds;
        scope.getClass();
        if (!isMultiCartEnabled(scope) || (retainedScopeMetadata = getRetainedScopeMetadata(normalizedScope(scope))) == null || (selectedRxIds = retainedScopeMetadata.getSelectedRxIds()) == null) {
            return null;
        }
        return selectedRxIds;
    }

    @Override // in.swiggy.android.repositories.cart.services.IFoodCartMetadataService
    public int getSubscriptionPlanId(@NotNull String scope) {
        Integer subscriptionPlanId;
        scope.getClass();
        if (!isMultiCartEnabled(scope)) {
            return subscriptionPlanId(this.defaultCartService);
        }
        MroScopeMetadata retainedScopeMetadata = getRetainedScopeMetadata(normalizedScope(scope));
        if (retainedScopeMetadata == null || (subscriptionPlanId = retainedScopeMetadata.getSubscriptionPlanId()) == null) {
            return 0;
        }
        return subscriptionPlanId.intValue();
    }

    @Override // in.swiggy.android.repositories.cart.services.IInstamartCartOperationsService
    public boolean isInstamartCartEmpty() {
        return ((in.swiggy.android.repositories.cart.impl.b) this.defaultCartService.getInstamartCart()).f62766c == 0;
    }

    @Override // in.swiggy.android.repositories.cart.services.IFoodCartMetadataService
    public boolean isMroCartSession(@NotNull String scope) {
        scope.getClass();
        if (isMultiCartEnabled(scope)) {
            return isMroCartSessionInternal(normalizedScope(scope));
        }
        return false;
    }

    @Override // in.swiggy.android.repositories.cart.services.IMroCartService
    public boolean isMultiCartEnabledForScope(String scope) {
        return isMultiCartEnabled(scope);
    }

    @Override // in.swiggy.android.repositories.cart.services.IMroCartService
    public void mergeAdditionalContext(@NotNull MroCartContext context, @NotNull Map<String, String> additionalContext) {
        context.getClass();
        additionalContext.getClass();
        Map<String, String> mapNormalizedAdditionalContext = normalizedAdditionalContext(additionalContext);
        if (mapNormalizedAdditionalContext == null) {
            return;
        }
        Map<String, String> additionalContext2 = getAdditionalContext(context);
        if (additionalContext2 == null) {
            additionalContext2 = p0.c();
        }
        setAdditionalContext(context, p0.k(additionalContext2, mapNormalizedAdditionalContext));
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartPageLifecycleObserver
    public void onCartPageClosed() {
        this.isCartPageOpen = false;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartPageLifecycleObserver
    public void onCartPageOpened() {
        this.isCartPageOpen = true;
    }

    @Override // in.swiggy.android.repositories.cart.services.IMroCartService
    public void removeAdditionalContextKeys(@NotNull MroCartContext context, @NotNull Set<String> keys) {
        context.getClass();
        keys.getClass();
        if (keys.isEmpty()) {
            return;
        }
        Map<String, String> additionalContext = getAdditionalContext(context);
        if (additionalContext == null) {
            additionalContext = p0.c();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(additionalContext);
        Set setKeySet = linkedHashMap.keySet();
        setKeySet.getClass();
        setKeySet.removeAll(f0.w(keys));
        Map<String, String> mapJ = p0.j(linkedHashMap);
        if (mapJ.size() == additionalContext.size()) {
            return;
        }
        if (mapJ.isEmpty()) {
            mapJ = null;
        }
        setAdditionalContext(context, mapJ);
    }

    @Override // in.swiggy.android.repositories.cart.services.IInstamartCartOperationsService
    public void removeInstamartCartChangedListener(@NotNull in.swiggy.android.repositories.cart.interfaces.e listener) {
        listener.getClass();
        this.defaultCartService.removeOnIMCartChangedListener(listener);
    }

    @Override // in.swiggy.android.repositories.cart.services.IFoodCartMetadataService
    public void retainCartSource(@NotNull String scope, String cartSource) {
        scope.getClass();
        if (cartSource == null) {
            cartSource = "";
        }
        if (!isMultiCartEnabled(scope)) {
            retainCartSourceIfAllowed(this.defaultCartService, cartSource);
            return;
        }
        String strNormalizedScope = normalizedScope(scope);
        if (Intrinsics.e(getRetainedLastCheckoutScope(), strNormalizedScope) && (cartSource = retainCartSourceIfAllowed(this.defaultCartService, cartSource)) == null) {
            cartSource = cartSource(this.defaultCartService);
        }
        retainCartSourceMetadata(strNormalizedScope, cartSource);
    }

    @Override // in.swiggy.android.repositories.cart.services.IFoodCartMetadataService
    public void retainParentCartMetadata(@NotNull String scope, @NotNull MroParentCartMetadata metadata) {
        scope.getClass();
        metadata.getClass();
        String strNormalizedScope = normalizedScope(scope);
        if (isMultiCartEnabled(strNormalizedScope)) {
            updateRetainedState(new in.swiggy.android.dls.compose.filterchip.dropdown.a(metadata, this, strNormalizedScope, 17));
        }
    }

    @Override // in.swiggy.android.repositories.cart.services.IFoodCartMetadataService
    public void retainSelectedRestaurantIds(@NotNull String scope, List<String> restaurantIds) {
        scope.getClass();
        String strNormalizedScope = normalizedScope(scope);
        if (isMultiCartEnabled(strNormalizedScope)) {
            updateRetainedState(new in.swiggy.android.dls.compose.filterchip.dropdown.a(this, strNormalizedScope, restaurantIds, 18));
        }
    }

    @Override // in.swiggy.android.repositories.cart.services.IFoodCartMetadataService
    public void retainSubscriptionPlanId(@NotNull String scope, int subscriptionPlanId) {
        scope.getClass();
        if (isMultiCartEnabled(scope)) {
            retainSubscriptionPlanIdMetadata(scope, subscriptionPlanId);
            emitScopedCartChange$default(this, scope, false, 2, null);
            return;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = this.defaultCartService.getCart();
        if (cart != null) {
            cart.q(subscriptionPlanId);
        }
        this.defaultCartService.save();
        emitDefaultCartChange();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartOperationsService
    public void runCartMigrationIfNeeded() {
        if (this.migrationRanThisSession.compareAndSet(false, true)) {
            boolean zIsFoodMultiCartEnabled = isFoodMultiCartEnabled();
            boolean zContains = this.sharedPreferences.contains(LAST_SEEN_FOOD_MULTI_ENABLED_KEY);
            boolean z = this.sharedPreferences.getBoolean(LAST_SEEN_FOOD_MULTI_ENABLED_KEY, false);
            if (zContains && z != zIsFoodMultiCartEnabled) {
                clearAllCartsOnFoodMultiTransition();
            }
            this.sharedPreferences.edit().putBoolean(LAST_SEEN_FOOD_MULTI_ENABLED_KEY, zIsFoodMultiCartEnabled).apply();
        }
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartOperationsService
    public void saveAllFoodCartsForAllScopes() {
        Iterator<T> it = getFoodCartPersistenceTargets().iterator();
        while (it.hasNext()) {
            saveFoodCart((ICartService) it.next());
        }
    }

    @Override // in.swiggy.android.repositories.cart.services.IInstamartCartOperationsService
    public void saveInstamartCart() {
        this.defaultCartService.saveIMCart();
    }

    @Override // in.swiggy.android.repositories.cart.services.IInstamartCartOperationsService
    public void setInstamartCartChangedListener(@NotNull in.swiggy.android.repositories.cart.interfaces.e listener) {
        listener.getClass();
        this.defaultCartService.setOnIMCartChangedListener(listener);
    }

    @Override // in.swiggy.android.repositories.cart.services.IFoodCartMetadataService
    public boolean shouldRefreshPage(@NotNull String scope) {
        Boolean shouldRefreshPage;
        scope.getClass();
        if (!isMultiCartEnabled(scope)) {
            return shouldRefreshPage(this.defaultCartService);
        }
        MroScopeMetadata retainedScopeMetadata = getRetainedScopeMetadata(normalizedScope(scope));
        if (retainedScopeMetadata == null || (shouldRefreshPage = retainedScopeMetadata.getShouldRefreshPage()) == null) {
            return false;
        }
        return shouldRefreshPage.booleanValue();
    }

    @Override // in.swiggy.android.repositories.cart.services.IMroCartService
    @NotNull
    public io.reactivex.d<Unit> subscribeActiveCartChanges() {
        io.reactivex.processors.b bVar = this.activeCartChanges;
        bVar.getClass();
        return new io.reactivex.internal.operators.flowable.e0(bVar, 0);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartScopeChangeObserver
    @NotNull
    public io.reactivex.d<MroCartScopeSnapshot> subscribeCartChangesForScope(@NotNull String scope, boolean emitInitial) {
        scope.getClass();
        g gVar = new g(this, scope, emitInitial);
        int i2 = io.reactivex.d.f86431a;
        return new io.reactivex.internal.operators.flowable.f(gVar, 0);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartOperationsService
    @NotNull
    public io.reactivex.d<MroFirstItemAddedEvent> subscribeFirstFoodItemAdded() {
        return this.firstFoodItemAddedEvents.j();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartOperationsService
    @NotNull
    public io.reactivex.d<Unit> subscribeFoodCartFlushes() {
        io.reactivex.processors.b bVar = this.foodCartFlushes;
        bVar.getClass();
        return new io.reactivex.internal.operators.flowable.e0(bVar, 0);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartOperationsService
    public void syncDeliveryAddressToRemainingCarts(Address address, @NotNull Set<? extends ICartService> excludedCartServices) {
        excludedCartServices.getClass();
        List<ICartService> foodCartDeliveryAddressTargets = getFoodCartDeliveryAddressTargets();
        ArrayList arrayList = new ArrayList();
        for (Object obj : foodCartDeliveryAddressTargets) {
            if (!excludedCartServices.contains((ICartService) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (updateDeliveryAddress((ICartService) obj2, address)) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        emitCartChangesForServices(arrayList2);
    }

    private final boolean shouldRefreshPage(ICartService iCartService) {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        if (cart != null) {
            return cart.W();
        }
        return false;
    }

    @Override // in.swiggy.android.repositories.cart.services.IMroCartService
    public void setAdditionalContext(@NotNull MroCartContext context, Map<String, String> additionalContext) {
        context.getClass();
        if (!isMultiCartEnabled(context.getScope())) {
            setAdditionalContext(this.defaultCartService, additionalContext);
            emitDefaultCartChange();
            return;
        }
        MroCartContext mroCartContextNormalized = normalized(context);
        String scope = mroCartContextNormalized.getScope();
        Map<String, String> mapNormalizedAdditionalContext = normalizedAdditionalContext(additionalContext);
        retainAdditionalContextMetadata(scope, mapNormalizedAdditionalContext);
        applyAdditionalContextToScope(mroCartContextNormalized, mapNormalizedAdditionalContext);
        emitScopedCartChange$default(this, scope, false, 2, null);
    }
}
