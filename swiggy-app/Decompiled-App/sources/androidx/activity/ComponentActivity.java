package androidx.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.core.app.b1;
import androidx.core.app.c1;
import androidx.core.app.d1;
import androidx.core.app.f1;
import androidx.fragment.app.s0;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ReportFragment;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Þ\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 Í\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\u00022\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u00022\u00020\u000f2\u00020\u0002:\bÎ\u0001\u008d\u0001Ï\u0001Ð\u0001J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0015¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0017¢\u0006\u0004\b\u0017\u0010\u0016J\u0019\u0010\u001a\u001a\u00020\u00122\b\b\u0001\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001a\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001a\u0010\u001eJ#\u0010\u001a\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\u001a\u0010!J#\u0010\"\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0012H\u0017¢\u0006\u0004\b#\u0010$J\u0011\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b,\u0010+J)\u00101\u001a\u0002002\u0006\u0010-\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00103\u001a\u0002002\u0006\u0010-\u001a\u00020\u00182\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020\u00122\u0006\u0010-\u001a\u00020\u00182\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\u00122\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u001f\u00109\u001a\u00020\u00122\u0006\u00108\u001a\u0002072\u0006\u0010;\u001a\u00020\u0003H\u0016¢\u0006\u0004\b9\u0010<J'\u00109\u001a\u00020\u00122\u0006\u00108\u001a\u0002072\u0006\u0010;\u001a\u00020\u00032\u0006\u0010>\u001a\u00020=H\u0017¢\u0006\u0004\b9\u0010?J\u0017\u0010@\u001a\u00020\u00122\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b@\u0010:J\u000f\u0010A\u001a\u00020\u0012H\u0016¢\u0006\u0004\bA\u0010$J\u000f\u0010B\u001a\u00020\u0012H\u0017¢\u0006\u0004\bB\u0010$J\u001f\u0010F\u001a\u00020\u00122\u0006\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u00020\u0018H\u0017¢\u0006\u0004\bF\u0010GJ)\u0010F\u001a\u00020\u00122\u0006\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u00020\u00182\b\u0010H\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\bF\u0010IJA\u0010O\u001a\u00020\u00122\u0006\u0010D\u001a\u00020J2\u0006\u0010E\u001a\u00020\u00182\b\u0010K\u001a\u0004\u0018\u00010C2\u0006\u0010L\u001a\u00020\u00182\u0006\u0010M\u001a\u00020\u00182\u0006\u0010N\u001a\u00020\u0018H\u0017¢\u0006\u0004\bO\u0010PJK\u0010O\u001a\u00020\u00122\u0006\u0010D\u001a\u00020J2\u0006\u0010E\u001a\u00020\u00182\b\u0010K\u001a\u0004\u0018\u00010C2\u0006\u0010L\u001a\u00020\u00182\u0006\u0010M\u001a\u00020\u00182\u0006\u0010N\u001a\u00020\u00182\b\u0010H\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\bO\u0010QJI\u0010[\u001a\b\u0012\u0004\u0012\u00028\u00000Z\"\u0004\b\u0000\u0010R\"\u0004\b\u0001\u0010S2\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010T2\u0006\u0010W\u001a\u00020V2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00010X¢\u0006\u0004\b[\u0010\\JA\u0010[\u001a\b\u0012\u0004\u0012\u00028\u00000Z\"\u0004\b\u0000\u0010R\"\u0004\b\u0001\u0010S2\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010T2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00010X¢\u0006\u0004\b[\u0010]J\u0017\u0010`\u001a\u00020\u00122\u0006\u0010_\u001a\u00020^H\u0017¢\u0006\u0004\b`\u0010aJ\u001b\u0010c\u001a\u00020\u00122\f\u0010)\u001a\b\u0012\u0004\u0012\u00020^0b¢\u0006\u0004\bc\u0010dJ\u001b\u0010e\u001a\u00020\u00122\f\u0010)\u001a\b\u0012\u0004\u0012\u00020^0b¢\u0006\u0004\be\u0010dJ\u0017\u0010g\u001a\u00020\u00122\u0006\u0010f\u001a\u00020\u0018H\u0017¢\u0006\u0004\bg\u0010\u001bJ\u001b\u0010h\u001a\u00020\u00122\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00180b¢\u0006\u0004\bh\u0010dJ\u001b\u0010i\u001a\u00020\u00122\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00180b¢\u0006\u0004\bi\u0010dJ\u0017\u0010j\u001a\u00020\u00122\u0006\u0010D\u001a\u00020CH\u0015¢\u0006\u0004\bj\u0010kJ\u001b\u0010l\u001a\u00020\u00122\f\u0010)\u001a\b\u0012\u0004\u0012\u00020C0b¢\u0006\u0004\bl\u0010dJ\u001b\u0010m\u001a\u00020\u00122\f\u0010)\u001a\b\u0012\u0004\u0012\u00020C0b¢\u0006\u0004\bm\u0010dJ\u0017\u0010o\u001a\u00020\u00122\u0006\u0010n\u001a\u000200H\u0017¢\u0006\u0004\bo\u0010pJ\u001f\u0010o\u001a\u00020\u00122\u0006\u0010n\u001a\u0002002\u0006\u0010_\u001a\u00020^H\u0017¢\u0006\u0004\bo\u0010qJ\u001b\u0010s\u001a\u00020\u00122\f\u0010)\u001a\b\u0012\u0004\u0012\u00020r0b¢\u0006\u0004\bs\u0010dJ\u001b\u0010t\u001a\u00020\u00122\f\u0010)\u001a\b\u0012\u0004\u0012\u00020r0b¢\u0006\u0004\bt\u0010dJ\u0017\u0010v\u001a\u00020\u00122\u0006\u0010u\u001a\u000200H\u0017¢\u0006\u0004\bv\u0010pJ\u001f\u0010v\u001a\u00020\u00122\u0006\u0010u\u001a\u0002002\u0006\u0010_\u001a\u00020^H\u0017¢\u0006\u0004\bv\u0010qJ\u001b\u0010x\u001a\u00020\u00122\f\u0010)\u001a\b\u0012\u0004\u0012\u00020w0b¢\u0006\u0004\bx\u0010dJ\u001b\u0010y\u001a\u00020\u00122\f\u0010)\u001a\b\u0012\u0004\u0012\u00020w0b¢\u0006\u0004\by\u0010dJ\u000f\u0010z\u001a\u00020\u0012H\u0015¢\u0006\u0004\bz\u0010$J\u0015\u0010|\u001a\u00020\u00122\u0006\u0010)\u001a\u00020{¢\u0006\u0004\b|\u0010}J\u0015\u0010~\u001a\u00020\u00122\u0006\u0010)\u001a\u00020{¢\u0006\u0004\b~\u0010}J\u000f\u0010\u007f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u007f\u0010$R\u0018\u0010\u0081\u0001\u001a\u00030\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001f\u0010\u0087\u0001\u001a\u00030\u0086\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u0012\u0005\b\u0089\u0001\u0010$R\u001c\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0018\u0010\u008e\u0001\u001a\u00030\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R!\u0010\u0095\u0001\u001a\u00030\u0090\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0018\u0010\u0096\u0001\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010RR\u0018\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001c\u0010\u009a\u0001\u001a\u00020V8\u0006¢\u0006\u0010\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R$\u0010\u009f\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020^0b0\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R$\u0010¡\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180b0\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010 \u0001R$\u0010¢\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0b0\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010 \u0001R$\u0010£\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020r0b0\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010 \u0001R$\u0010¤\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020w0b0\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010 \u0001R\u001e\u0010¥\u0001\u001a\t\u0012\u0004\u0012\u00020{0\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010 \u0001R\u0019\u0010¦\u0001\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u0019\u0010¨\u0001\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010§\u0001R!\u0010\u00ad\u0001\u001a\u00030©\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bª\u0001\u0010\u0092\u0001\u001a\u0006\b«\u0001\u0010¬\u0001R!\u0010²\u0001\u001a\u00030®\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b¯\u0001\u0010\u0092\u0001\u001a\u0006\b°\u0001\u0010±\u0001R!\u0010·\u0001\u001a\u00030³\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b´\u0001\u0010\u0092\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001R\u0018\u0010¹\u0001\u001a\u0004\u0018\u00010\u00028WX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¸\u0001\u0010\u0016R\u0018\u0010½\u0001\u001a\u00030º\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b»\u0001\u0010¼\u0001R\u0018\u0010À\u0001\u001a\u00030\u008a\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b¾\u0001\u0010¿\u0001R\u0018\u0010Ä\u0001\u001a\u00030Á\u00018WX\u0096\u0004¢\u0006\b\u001a\u0006\bÂ\u0001\u0010Ã\u0001R\u0018\u0010È\u0001\u001a\u00030Å\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÆ\u0001\u0010Ç\u0001R\u0015\u0010Ì\u0001\u001a\u00030É\u00018F¢\u0006\b\u001a\u0006\bÊ\u0001\u0010Ë\u0001¨\u0006Ñ\u0001"}, d2 = {"Landroidx/activity/ComponentActivity;", "Landroidx/core/app/ComponentActivity;", "", "Landroidx/lifecycle/LifecycleOwner;", "Landroidx/lifecycle/ViewModelStoreOwner;", "Landroidx/lifecycle/HasDefaultViewModelProviderFactory;", "Landroidx/savedstate/h;", "Landroidx/activity/k0;", "Landroidx/navigationevent/d;", "Landroidx/activity/result/h;", "Landroidx/core/content/c;", "Landroidx/core/content/d;", "Landroidx/core/app/c1;", "Landroidx/core/app/b1;", "Landroidx/core/app/d1;", "Landroidx/core/view/m;", "Landroid/os/Bundle;", "outState", "", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onRetainNonConfigurationInstance", "()Ljava/lang/Object;", "onRetainCustomNonConfigurationInstance", "", "layoutResID", "setContentView", "(I)V", "Landroid/view/View;", "view", "(Landroid/view/View;)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "addContentView", "initializeViewTreeOwners", "()V", "Landroid/content/Context;", "peekAvailableContext", "()Landroid/content/Context;", "Landroidx/activity/contextaware/b;", "listener", "addOnContextAvailableListener", "(Landroidx/activity/contextaware/b;)V", "removeOnContextAvailableListener", "featureId", "Landroid/view/Menu;", "menu", "", "onPreparePanel", "(ILandroid/view/View;Landroid/view/Menu;)Z", "onCreatePanelMenu", "(ILandroid/view/Menu;)Z", "onPanelClosed", "(ILandroid/view/Menu;)V", "Landroidx/core/view/s;", "provider", "addMenuProvider", "(Landroidx/core/view/s;)V", "owner", "(Landroidx/core/view/s;Landroidx/lifecycle/LifecycleOwner;)V", "Landroidx/lifecycle/Lifecycle$State;", "state", "(Landroidx/core/view/s;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;)V", "removeMenuProvider", "invalidateMenu", "onBackPressed", "Landroid/content/Intent;", "intent", "requestCode", "startActivityForResult", "(Landroid/content/Intent;I)V", "options", "(Landroid/content/Intent;ILandroid/os/Bundle;)V", "Landroid/content/IntentSender;", "fillInIntent", "flagsMask", "flagsValues", "extraFlags", "startIntentSenderForResult", "(Landroid/content/IntentSender;ILandroid/content/Intent;III)V", "(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V", "I", "O", "Landroidx/activity/result/contract/a;", "contract", "Landroidx/activity/result/g;", "registry", "Landroidx/activity/result/a;", "callback", "Landroidx/activity/result/b;", "registerForActivityResult", "(Landroidx/activity/result/contract/a;Landroidx/activity/result/g;Landroidx/activity/result/a;)Landroidx/activity/result/b;", "(Landroidx/activity/result/contract/a;Landroidx/activity/result/a;)Landroidx/activity/result/b;", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Landroidx/core/util/a;", "addOnConfigurationChangedListener", "(Landroidx/core/util/a;)V", "removeOnConfigurationChangedListener", FirebaseAnalytics.Param.LEVEL, "onTrimMemory", "addOnTrimMemoryListener", "removeOnTrimMemoryListener", "onNewIntent", "(Landroid/content/Intent;)V", "addOnNewIntentListener", "removeOnNewIntentListener", "isInMultiWindowMode", "onMultiWindowModeChanged", "(Z)V", "(ZLandroid/content/res/Configuration;)V", "Landroidx/core/app/s;", "addOnMultiWindowModeChangedListener", "removeOnMultiWindowModeChangedListener", "isInPictureInPictureMode", "onPictureInPictureModeChanged", "Landroidx/core/app/f1;", "addOnPictureInPictureModeChangedListener", "removeOnPictureInPictureModeChangedListener", "onUserLeaveHint", "Ljava/lang/Runnable;", "addOnUserLeaveHintListener", "(Ljava/lang/Runnable;)V", "removeOnUserLeaveHintListener", "reportFullyDrawn", "Landroidx/activity/contextaware/a;", "contextAwareHelper", "Landroidx/activity/contextaware/a;", "Landroidx/core/view/q;", "menuHostHelper", "Landroidx/core/view/q;", "Landroidx/savedstate/g;", "savedStateRegistryController", "Landroidx/savedstate/g;", "getSavedStateRegistryController$annotations", "Landroidx/lifecycle/ViewModelStore;", "_viewModelStore", "Landroidx/lifecycle/ViewModelStore;", "Landroidx/activity/n;", "reportFullyDrawnExecutor", "Landroidx/activity/n;", "Landroidx/activity/b0;", "fullyDrawnReporter$delegate", "Lkotlin/Lazy;", "getFullyDrawnReporter", "()Landroidx/activity/b0;", "fullyDrawnReporter", "contentLayoutId", "Ljava/util/concurrent/atomic/AtomicInteger;", "nextLocalRequestCode", "Ljava/util/concurrent/atomic/AtomicInteger;", "activityResultRegistry", "Landroidx/activity/result/g;", "getActivityResultRegistry", "()Landroidx/activity/result/g;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "onConfigurationChangedListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "onTrimMemoryListeners", "onNewIntentListeners", "onMultiWindowModeChangedListeners", "onPictureInPictureModeChangedListeners", "onUserLeaveHintListeners", "dispatchingOnMultiWindowModeChanged", "Z", "dispatchingOnPictureInPictureModeChanged", "Landroidx/navigationevent/a;", "onBackPressedInput$delegate", "getOnBackPressedInput", "()Landroidx/navigationevent/a;", "onBackPressedInput", "Landroidx/lifecycle/ViewModelProvider$Factory;", "defaultViewModelProviderFactory$delegate", "getDefaultViewModelProviderFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "defaultViewModelProviderFactory", "Landroidx/activity/i0;", "onBackPressedDispatcher$delegate", "getOnBackPressedDispatcher", "()Landroidx/activity/i0;", "onBackPressedDispatcher", "getLastCustomNonConfigurationInstance", "lastCustomNonConfigurationInstance", "Landroidx/lifecycle/Lifecycle;", "getLifecycle", "()Landroidx/lifecycle/Lifecycle;", "lifecycle", "getViewModelStore", "()Landroidx/lifecycle/ViewModelStore;", "viewModelStore", "Landroidx/lifecycle/viewmodel/CreationExtras;", "getDefaultViewModelCreationExtras", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "defaultViewModelCreationExtras", "Landroidx/navigationevent/c;", "getNavigationEventDispatcher", "()Landroidx/navigationevent/c;", "navigationEventDispatcher", "Landroidx/savedstate/f;", "getSavedStateRegistry", "()Landroidx/savedstate/f;", "savedStateRegistry", "Companion", "androidx/activity/m", "androidx/activity/p", "androidx/activity/l", "activity"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ComponentActivity extends androidx.core.app.ComponentActivity implements LifecycleOwner, ViewModelStoreOwner, HasDefaultViewModelProviderFactory, androidx.savedstate.h, k0, androidx.navigationevent.d, androidx.activity.result.h, androidx.core.content.c, androidx.core.content.d, c1, b1, d1, androidx.core.view.m {

    @NotNull
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";

    @NotNull
    private static final l Companion = new l();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f114h = 0;
    private ViewModelStore _viewModelStore;

    @NotNull
    private final androidx.activity.result.g activityResultRegistry;
    private int contentLayoutId;

    @NotNull
    private final androidx.activity.contextaware.a contextAwareHelper;

    /* JADX INFO: renamed from: defaultViewModelProviderFactory$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy defaultViewModelProviderFactory;
    private boolean dispatchingOnMultiWindowModeChanged;
    private boolean dispatchingOnPictureInPictureModeChanged;

    /* JADX INFO: renamed from: fullyDrawnReporter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy fullyDrawnReporter;

    @NotNull
    private final androidx.core.view.q menuHostHelper;

    @NotNull
    private final AtomicInteger nextLocalRequestCode;

    /* JADX INFO: renamed from: onBackPressedDispatcher$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy onBackPressedDispatcher;

    /* JADX INFO: renamed from: onBackPressedInput$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy onBackPressedInput;

    @NotNull
    private final CopyOnWriteArrayList<androidx.core.util.a> onConfigurationChangedListeners;

    @NotNull
    private final CopyOnWriteArrayList<androidx.core.util.a> onMultiWindowModeChangedListeners;

    @NotNull
    private final CopyOnWriteArrayList<androidx.core.util.a> onNewIntentListeners;

    @NotNull
    private final CopyOnWriteArrayList<androidx.core.util.a> onPictureInPictureModeChangedListeners;

    @NotNull
    private final CopyOnWriteArrayList<androidx.core.util.a> onTrimMemoryListeners;

    @NotNull
    private final CopyOnWriteArrayList<Runnable> onUserLeaveHintListeners;

    @NotNull
    private final n reportFullyDrawnExecutor;

    @NotNull
    private final androidx.savedstate.g savedStateRegistryController;

    public ComponentActivity() {
        this.contextAwareHelper = new androidx.activity.contextaware.a();
        this.menuHostHelper = new androidx.core.view.q(new c(this, 0));
        androidx.savedstate.internal.a aVar = new androidx.savedstate.internal.a(this, new androidx.compose.foundation.relocation.b(this, 19));
        this.savedStateRegistryController = new androidx.savedstate.g(aVar);
        this.reportFullyDrawnExecutor = new p(this);
        final int i2 = 0;
        this.fullyDrawnReporter = LazyKt.lazy(new Function0(this) { // from class: androidx.activity.g
            public final /* synthetic */ ComponentActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                ComponentActivity componentActivity = this.b;
                switch (i3) {
                    case 0:
                        return ComponentActivity.s0(componentActivity);
                    case 1:
                        int i4 = ComponentActivity.f114h;
                        androidx.navigationevent.a aVar2 = new androidx.navigationevent.a();
                        componentActivity.getF33883i().b(aVar2);
                        return aVar2;
                    case 2:
                        int i5 = ComponentActivity.f114h;
                        return new SavedStateViewModelFactory(componentActivity.getApplication(), componentActivity, componentActivity.getIntent() != null ? componentActivity.getIntent().getExtras() : null);
                    default:
                        int i6 = ComponentActivity.f114h;
                        i0 i0Var = new i0(new c(componentActivity, 1));
                        if (Build.VERSION.SDK_INT >= 33) {
                            int i7 = 0;
                            if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                                componentActivity.getLifecycle().addObserver(new f(i7, i0Var, componentActivity));
                            } else {
                                new Handler(Looper.getMainLooper()).post(new d(i7, componentActivity, i0Var));
                            }
                        }
                        return i0Var;
                }
            }
        });
        this.nextLocalRequestCode = new AtomicInteger();
        this.activityResultRegistry = new r(this);
        this.onConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.onTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.onNewIntentListeners = new CopyOnWriteArrayList<>();
        this.onMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onUserLeaveHintListeners = new CopyOnWriteArrayList<>();
        final int i3 = 1;
        this.onBackPressedInput = LazyKt.lazy(new Function0(this) { // from class: androidx.activity.g
            public final /* synthetic */ ComponentActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                ComponentActivity componentActivity = this.b;
                switch (i4) {
                    case 0:
                        return ComponentActivity.s0(componentActivity);
                    case 1:
                        int i5 = ComponentActivity.f114h;
                        androidx.navigationevent.a aVar2 = new androidx.navigationevent.a();
                        componentActivity.getF33883i().b(aVar2);
                        return aVar2;
                    case 2:
                        int i6 = ComponentActivity.f114h;
                        return new SavedStateViewModelFactory(componentActivity.getApplication(), componentActivity, componentActivity.getIntent() != null ? componentActivity.getIntent().getExtras() : null);
                    default:
                        int i7 = ComponentActivity.f114h;
                        i0 i0Var = new i0(new c(componentActivity, 1));
                        if (Build.VERSION.SDK_INT >= 33) {
                            int i8 = 0;
                            if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                                componentActivity.getLifecycle().addObserver(new f(i8, i0Var, componentActivity));
                            } else {
                                new Handler(Looper.getMainLooper()).post(new d(i8, componentActivity, i0Var));
                            }
                        }
                        return i0Var;
                }
            }
        });
        if (getLifecycle() == null) {
            defpackage.e.f("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
            throw null;
        }
        final int i4 = 0;
        getLifecycle().addObserver(new LifecycleEventObserver(this) { // from class: androidx.activity.h
            public final /* synthetic */ ComponentActivity b;

            {
                this.b = this;
            }

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                Window window;
                View viewPeekDecorView;
                int i5 = i4;
                ComponentActivity componentActivity = this.b;
                switch (i5) {
                    case 0:
                        int i6 = ComponentActivity.f114h;
                        lifecycleOwner.getClass();
                        event.getClass();
                        if (event == Lifecycle.Event.ON_STOP && (window = componentActivity.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        ComponentActivity.t0(componentActivity, lifecycleOwner, event);
                        break;
                }
            }
        });
        final int i5 = 1;
        getLifecycle().addObserver(new LifecycleEventObserver(this) { // from class: androidx.activity.h
            public final /* synthetic */ ComponentActivity b;

            {
                this.b = this;
            }

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                Window window;
                View viewPeekDecorView;
                int i6 = i5;
                ComponentActivity componentActivity = this.b;
                switch (i6) {
                    case 0:
                        int i7 = ComponentActivity.f114h;
                        lifecycleOwner.getClass();
                        event.getClass();
                        if (event == Lifecycle.Event.ON_STOP && (window = componentActivity.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        ComponentActivity.t0(componentActivity, lifecycleOwner, event);
                        break;
                }
            }
        });
        getLifecycle().addObserver(new k(this));
        aVar.a();
        SavedStateHandleSupport.enableSavedStateHandles(this);
        getSavedStateRegistry().c(ACTIVITY_RESULT_TAG, new i(this, 0));
        addOnContextAvailableListener(new androidx.activity.contextaware.b() { // from class: androidx.activity.j
            @Override // androidx.activity.contextaware.b
            public final void a(ComponentActivity componentActivity) {
                ComponentActivity.w0(this.f172a, componentActivity);
            }
        });
        final int i6 = 2;
        this.defaultViewModelProviderFactory = LazyKt.lazy(new Function0(this) { // from class: androidx.activity.g
            public final /* synthetic */ ComponentActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                ComponentActivity componentActivity = this.b;
                switch (i7) {
                    case 0:
                        return ComponentActivity.s0(componentActivity);
                    case 1:
                        int i8 = ComponentActivity.f114h;
                        androidx.navigationevent.a aVar2 = new androidx.navigationevent.a();
                        componentActivity.getF33883i().b(aVar2);
                        return aVar2;
                    case 2:
                        int i9 = ComponentActivity.f114h;
                        return new SavedStateViewModelFactory(componentActivity.getApplication(), componentActivity, componentActivity.getIntent() != null ? componentActivity.getIntent().getExtras() : null);
                    default:
                        int i10 = ComponentActivity.f114h;
                        i0 i0Var = new i0(new c(componentActivity, 1));
                        if (Build.VERSION.SDK_INT >= 33) {
                            int i11 = 0;
                            if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                                componentActivity.getLifecycle().addObserver(new f(i11, i0Var, componentActivity));
                            } else {
                                new Handler(Looper.getMainLooper()).post(new d(i11, componentActivity, i0Var));
                            }
                        }
                        return i0Var;
                }
            }
        });
        final int i7 = 3;
        this.onBackPressedDispatcher = LazyKt.lazy(new Function0(this) { // from class: androidx.activity.g
            public final /* synthetic */ ComponentActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                ComponentActivity componentActivity = this.b;
                switch (i8) {
                    case 0:
                        return ComponentActivity.s0(componentActivity);
                    case 1:
                        int i9 = ComponentActivity.f114h;
                        androidx.navigationevent.a aVar2 = new androidx.navigationevent.a();
                        componentActivity.getF33883i().b(aVar2);
                        return aVar2;
                    case 2:
                        int i10 = ComponentActivity.f114h;
                        return new SavedStateViewModelFactory(componentActivity.getApplication(), componentActivity, componentActivity.getIntent() != null ? componentActivity.getIntent().getExtras() : null);
                    default:
                        int i11 = ComponentActivity.f114h;
                        i0 i0Var = new i0(new c(componentActivity, 1));
                        if (Build.VERSION.SDK_INT >= 33) {
                            int i12 = 0;
                            if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                                componentActivity.getLifecycle().addObserver(new f(i12, i0Var, componentActivity));
                            } else {
                                new Handler(Looper.getMainLooper()).post(new d(i12, componentActivity, i0Var));
                            }
                        }
                        return i0Var;
                }
            }
        });
    }

    public static final void access$ensureViewModelStore(ComponentActivity componentActivity) {
        if (componentActivity._viewModelStore == null) {
            m mVar = (m) componentActivity.getLastNonConfigurationInstance();
            if (mVar != null) {
                componentActivity._viewModelStore = mVar.b;
            }
            if (componentActivity._viewModelStore == null) {
                componentActivity._viewModelStore = new ViewModelStore();
            }
        }
    }

    public static Bundle p0(ComponentActivity componentActivity) {
        Bundle bundle = new Bundle();
        androidx.activity.result.g gVar = componentActivity.activityResultRegistry;
        gVar.getClass();
        LinkedHashMap linkedHashMap = gVar.b;
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(gVar.f210d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(gVar.f213g));
        return bundle;
    }

    public static void r0(i0 i0Var, ComponentActivity componentActivity, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        lifecycleOwner.getClass();
        event.getClass();
        if (event == Lifecycle.Event.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = componentActivity.getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            i0Var.d(onBackInvokedDispatcher);
        }
    }

    public static b0 s0(ComponentActivity componentActivity) {
        return new b0(componentActivity.reportFullyDrawnExecutor, new e(componentActivity, 0));
    }

    public static void t0(ComponentActivity componentActivity, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        lifecycleOwner.getClass();
        event.getClass();
        if (event == Lifecycle.Event.ON_DESTROY) {
            componentActivity.contextAwareHelper.b = null;
            if (!componentActivity.isChangingConfigurations()) {
                componentActivity.get$viewModelStore().clear();
            }
            p pVar = (p) componentActivity.reportFullyDrawnExecutor;
            ComponentActivity componentActivity2 = pVar.f184d;
            componentActivity2.getWindow().getDecorView().removeCallbacks(pVar);
            componentActivity2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(pVar);
        }
    }

    public static void v0(ComponentActivity componentActivity) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e2) {
            if (!Intrinsics.e(e2.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e2;
            }
        } catch (NullPointerException e3) {
            if (!Intrinsics.e(e3.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e3;
            }
        }
    }

    public static void w0(ComponentActivity componentActivity, Context context) {
        context.getClass();
        Bundle bundleA = componentActivity.getSavedStateRegistry().a(ACTIVITY_RESULT_TAG);
        if (bundleA != null) {
            androidx.activity.result.g gVar = componentActivity.activityResultRegistry;
            LinkedHashMap linkedHashMap = gVar.b;
            LinkedHashMap linkedHashMap2 = gVar.f208a;
            Bundle bundle = gVar.f213g;
            ArrayList<Integer> integerArrayList = bundleA.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            ArrayList<String> stringArrayList2 = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            if (stringArrayList2 != null) {
                gVar.f210d.addAll(stringArrayList2);
            }
            Bundle bundle2 = bundleA.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            int size = stringArrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                String str = stringArrayList.get(i2);
                if (linkedHashMap.containsKey(str)) {
                    Integer num = (Integer) linkedHashMap.remove(str);
                    if (!bundle.containsKey(str)) {
                        kotlin.jvm.internal.u.k(linkedHashMap2).remove(num);
                    }
                }
                Integer num2 = integerArrayList.get(i2);
                num2.getClass();
                int iIntValue = num2.intValue();
                String str2 = stringArrayList.get(i2);
                str2.getClass();
                String str3 = str2;
                linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                gVar.b.put(str3, Integer.valueOf(iIntValue));
            }
        }
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams params) {
        initializeViewTreeOwners();
        n nVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((p) nVar).a(decorView);
        super.addContentView(view, params);
    }

    public void addMenuProvider(@NotNull androidx.core.view.s provider, @NotNull LifecycleOwner owner) {
        provider.getClass();
        owner.getClass();
        androidx.core.view.q qVar = this.menuHostHelper;
        qVar.b.add(provider);
        qVar.f9987a.run();
        Lifecycle lifecycle = owner.getLifecycle();
        HashMap map = qVar.f9988c;
        androidx.core.view.p pVar = (androidx.core.view.p) map.remove(provider);
        if (pVar != null) {
            pVar.f9982a.removeObserver(pVar.b);
            pVar.b = null;
        }
        map.put(provider, new androidx.core.view.p(lifecycle, new androidx.core.view.o(0, qVar, provider)));
    }

    @Override // androidx.core.content.c
    public final void addOnConfigurationChangedListener(@NotNull androidx.core.util.a listener) {
        listener.getClass();
        this.onConfigurationChangedListeners.add(listener);
    }

    public final void addOnContextAvailableListener(@NotNull androidx.activity.contextaware.b listener) {
        listener.getClass();
        androidx.activity.contextaware.a aVar = this.contextAwareHelper;
        aVar.getClass();
        ComponentActivity componentActivity = aVar.b;
        if (componentActivity != null) {
            listener.a(componentActivity);
        }
        aVar.f157a.add(listener);
    }

    @Override // androidx.core.app.b1
    public final void addOnMultiWindowModeChangedListener(@NotNull androidx.core.util.a listener) {
        listener.getClass();
        this.onMultiWindowModeChangedListeners.add(listener);
    }

    @Override // androidx.core.app.c1
    public final void addOnNewIntentListener(@NotNull androidx.core.util.a listener) {
        listener.getClass();
        this.onNewIntentListeners.add(listener);
    }

    @Override // androidx.core.app.d1
    public final void addOnPictureInPictureModeChangedListener(@NotNull androidx.core.util.a listener) {
        listener.getClass();
        this.onPictureInPictureModeChangedListeners.add(listener);
    }

    @Override // androidx.core.content.d
    public final void addOnTrimMemoryListener(@NotNull androidx.core.util.a listener) {
        listener.getClass();
        this.onTrimMemoryListeners.add(listener);
    }

    public final void addOnUserLeaveHintListener(@NotNull Runnable listener) {
        listener.getClass();
        this.onUserLeaveHintListeners.add(listener);
    }

    @Override // androidx.activity.result.h
    @NotNull
    public final androidx.activity.result.g getActivityResultRegistry() {
        return this.activityResultRegistry;
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    @NotNull
    public CreationExtras getDefaultViewModelCreationExtras() {
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras(null, 1, null);
        if (getApplication() != null) {
            mutableCreationExtras.set(ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY, getApplication());
        }
        mutableCreationExtras.set(SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY, this);
        mutableCreationExtras.set(SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            mutableCreationExtras.set(SavedStateHandleSupport.DEFAULT_ARGS_KEY, extras);
        }
        return mutableCreationExtras;
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    @NotNull
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return (ViewModelProvider.Factory) this.defaultViewModelProviderFactory.getF87262a();
    }

    @NotNull
    public b0 getFullyDrawnReporter() {
        return (b0) this.fullyDrawnReporter.getF87262a();
    }

    @kotlin.d
    public Object getLastCustomNonConfigurationInstance() {
        m mVar = (m) getLastNonConfigurationInstance();
        if (mVar != null) {
            return mVar.f175a;
        }
        return null;
    }

    @Override // androidx.core.app.ComponentActivity, androidx.lifecycle.LifecycleOwner
    @NotNull
    public Lifecycle getLifecycle() {
        return super.getLifecycle();
    }

    @Override // androidx.navigationevent.d
    @NotNull
    /* JADX INFO: renamed from: getNavigationEventDispatcher */
    public androidx.navigationevent.c getF33883i() {
        return getOnBackPressedDispatcher().b;
    }

    @Override // androidx.activity.k0
    @NotNull
    public final i0 getOnBackPressedDispatcher() {
        return (i0) this.onBackPressedDispatcher.getF87262a();
    }

    @Override // androidx.savedstate.h
    @NotNull
    public final androidx.savedstate.f getSavedStateRegistry() {
        return this.savedStateRegistryController.b;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    @NotNull
    /* JADX INFO: renamed from: getViewModelStore */
    public ViewModelStore get$viewModelStore() {
        if (getApplication() == null) {
            defpackage.e.f("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        if (this._viewModelStore == null) {
            m mVar = (m) getLastNonConfigurationInstance();
            if (mVar != null) {
                this._viewModelStore = mVar.b;
            }
            if (this._viewModelStore == null) {
                this._viewModelStore = new ViewModelStore();
            }
        }
        ViewModelStore viewModelStore = this._viewModelStore;
        viewModelStore.getClass();
        return viewModelStore;
    }

    public void initializeViewTreeOwners() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ViewTreeLifecycleOwner.set(decorView, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        ViewTreeViewModelStoreOwner.set(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(androidx.savedstate.a.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(l0.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        coil3.network.g.U(decorView5, this);
        View decorView6 = getWindow().getDecorView();
        decorView6.getClass();
        k.a.I(decorView6, this);
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        if (this.activityResultRegistry.a(i2, i3, intent)) {
            return;
        }
        super.onActivityResult(i2, i3, intent);
    }

    @Override // android.app.Activity
    @kotlin.d
    public void onBackPressed() {
        ((androidx.navigationevent.a) this.onBackPressedInput.getF87262a()).a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        newConfig.getClass();
        super.onConfigurationChanged(newConfig);
        Iterator<androidx.core.util.a> it = this.onConfigurationChangedListeners.iterator();
        it.getClass();
        while (it.hasNext()) {
            it.next().accept(newConfig);
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.savedStateRegistryController.a(bundle);
        androidx.activity.contextaware.a aVar = this.contextAwareHelper;
        aVar.getClass();
        aVar.b = this;
        Iterator it = aVar.f157a.iterator();
        while (it.hasNext()) {
            ((androidx.activity.contextaware.b) it.next()).a(this);
        }
        super.onCreate(bundle);
        ReportFragment.INSTANCE.injectIfNeededIn(this);
        int i2 = this.contentLayoutId;
        if (i2 != 0) {
            setContentView(i2);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int featureId, @NotNull Menu menu) {
        menu.getClass();
        if (featureId != 0) {
            return true;
        }
        super.onCreatePanelMenu(featureId, menu);
        androidx.core.view.q qVar = this.menuHostHelper;
        MenuInflater menuInflater = getMenuInflater();
        Iterator it = qVar.b.iterator();
        while (it.hasNext()) {
            ((s0) ((androidx.core.view.s) it.next())).f10786a.dispatchCreateOptionsMenu(menu, menuInflater);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        menuItem.getClass();
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        if (i2 == 0) {
            return this.menuHostHelper.a(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean isInMultiWindowMode, @NotNull Configuration newConfig) {
        newConfig.getClass();
        this.dispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(isInMultiWindowMode, newConfig);
            this.dispatchingOnMultiWindowModeChanged = false;
            Iterator<androidx.core.util.a> it = this.onMultiWindowModeChangedListeners.iterator();
            it.getClass();
            while (it.hasNext()) {
                it.next().accept(new androidx.core.app.s(isInMultiWindowMode, newConfig));
            }
        } catch (Throwable th) {
            this.dispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Iterator<androidx.core.util.a> it = this.onNewIntentListeners.iterator();
        it.getClass();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int featureId, @NotNull Menu menu) {
        menu.getClass();
        Iterator it = this.menuHostHelper.b.iterator();
        while (it.hasNext()) {
            ((s0) ((androidx.core.view.s) it.next())).f10786a.dispatchOptionsMenuClosed(menu);
        }
        super.onPanelClosed(featureId, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode, @NotNull Configuration newConfig) {
        newConfig.getClass();
        this.dispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(isInPictureInPictureMode, newConfig);
            this.dispatchingOnPictureInPictureModeChanged = false;
            Iterator<androidx.core.util.a> it = this.onPictureInPictureModeChangedListeners.iterator();
            it.getClass();
            while (it.hasNext()) {
                it.next().accept(new f1(isInPictureInPictureMode, newConfig));
            }
        } catch (Throwable th) {
            this.dispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int featureId, View view, @NotNull Menu menu) {
        menu.getClass();
        if (featureId != 0) {
            return true;
        }
        super.onPreparePanel(featureId, view, menu);
        Iterator it = this.menuHostHelper.b.iterator();
        while (it.hasNext()) {
            ((s0) ((androidx.core.view.s) it.next())).f10786a.dispatchPrepareOptionsMenu(menu);
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (this.activityResultRegistry.a(i2, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i2, strArr, iArr);
    }

    @kotlin.d
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        m mVar;
        Object objOnRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        ViewModelStore viewModelStore = this._viewModelStore;
        if (viewModelStore == null && (mVar = (m) getLastNonConfigurationInstance()) != null) {
            viewModelStore = mVar.b;
        }
        if (viewModelStore == null && objOnRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        m mVar2 = new m();
        mVar2.f175a = objOnRetainCustomNonConfigurationInstance;
        mVar2.b = viewModelStore;
        return mVar2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        outState.getClass();
        if (getLifecycle() instanceof LifecycleRegistry) {
            Lifecycle lifecycle = getLifecycle();
            lifecycle.getClass();
            ((LifecycleRegistry) lifecycle).setCurrentState(Lifecycle.State.CREATED);
        }
        super.onSaveInstanceState(outState);
        this.savedStateRegistryController.b(outState);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        Iterator<androidx.core.util.a> it = this.onTrimMemoryListeners.iterator();
        it.getClass();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(level));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator<Runnable> it = this.onUserLeaveHintListeners.iterator();
        it.getClass();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    public Context peekAvailableContext() {
        return this.contextAwareHelper.b;
    }

    @NotNull
    public final <I, O> androidx.activity.result.b registerForActivityResult(@NotNull androidx.activity.result.contract.a contract, @NotNull androidx.activity.result.g registry, @NotNull androidx.activity.result.a callback) {
        contract.getClass();
        registry.getClass();
        callback.getClass();
        return registry.d("activity_rq#" + this.nextLocalRequestCode.getAndIncrement(), this, contract, callback);
    }

    @Override // androidx.core.view.m
    public void removeMenuProvider(@NotNull androidx.core.view.s provider) {
        provider.getClass();
        this.menuHostHelper.b(provider);
    }

    @Override // androidx.core.content.c
    public final void removeOnConfigurationChangedListener(@NotNull androidx.core.util.a listener) {
        listener.getClass();
        this.onConfigurationChangedListeners.remove(listener);
    }

    public final void removeOnContextAvailableListener(@NotNull androidx.activity.contextaware.b listener) {
        listener.getClass();
        androidx.activity.contextaware.a aVar = this.contextAwareHelper;
        aVar.getClass();
        aVar.f157a.remove(listener);
    }

    @Override // androidx.core.app.b1
    public final void removeOnMultiWindowModeChangedListener(@NotNull androidx.core.util.a listener) {
        listener.getClass();
        this.onMultiWindowModeChangedListeners.remove(listener);
    }

    @Override // androidx.core.app.c1
    public final void removeOnNewIntentListener(@NotNull androidx.core.util.a listener) {
        listener.getClass();
        this.onNewIntentListeners.remove(listener);
    }

    @Override // androidx.core.app.d1
    public final void removeOnPictureInPictureModeChangedListener(@NotNull androidx.core.util.a listener) {
        listener.getClass();
        this.onPictureInPictureModeChangedListeners.remove(listener);
    }

    @Override // androidx.core.content.d
    public final void removeOnTrimMemoryListener(@NotNull androidx.core.util.a listener) {
        listener.getClass();
        this.onTrimMemoryListeners.remove(listener);
    }

    public final void removeOnUserLeaveHintListener(@NotNull Runnable listener) {
        listener.getClass();
        this.onUserLeaveHintListeners.remove(listener);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (com.bumptech.glide.d.b0()) {
                Trace.beginSection(com.bumptech.glide.d.E0("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            getFullyDrawnReporter().a();
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int layoutResID) {
        initializeViewTreeOwners();
        n nVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((p) nVar).a(decorView);
        super.setContentView(layoutResID);
    }

    @Override // android.app.Activity
    @kotlin.d
    public void startActivityForResult(@NotNull Intent intent, int requestCode) {
        intent.getClass();
        super.startActivityForResult(intent, requestCode);
    }

    @Override // android.app.Activity
    @kotlin.d
    public void startIntentSenderForResult(@NotNull IntentSender intent, int requestCode, Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags) throws IntentSender.SendIntentException {
        intent.getClass();
        super.startIntentSenderForResult(intent, requestCode, fillInIntent, flagsMask, flagsValues, extraFlags);
    }

    @Override // android.app.Activity
    @kotlin.d
    public void startActivityForResult(@NotNull Intent intent, int requestCode, Bundle options) {
        intent.getClass();
        super.startActivityForResult(intent, requestCode, options);
    }

    @Override // android.app.Activity
    @kotlin.d
    public void startIntentSenderForResult(@NotNull IntentSender intent, int requestCode, Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags, Bundle options) throws IntentSender.SendIntentException {
        intent.getClass();
        super.startIntentSenderForResult(intent, requestCode, fillInIntent, flagsMask, flagsValues, extraFlags, options);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        n nVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((p) nVar).a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams params) {
        initializeViewTreeOwners();
        n nVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((p) nVar).a(decorView);
        super.setContentView(view, params);
    }

    @NotNull
    public final <I, O> androidx.activity.result.b registerForActivityResult(@NotNull androidx.activity.result.contract.a contract, @NotNull androidx.activity.result.a callback) {
        contract.getClass();
        callback.getClass();
        return registerForActivityResult(contract, this.activityResultRegistry, callback);
    }

    @Override // android.app.Activity
    @kotlin.d
    public void onMultiWindowModeChanged(boolean isInMultiWindowMode) {
        if (this.dispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<androidx.core.util.a> it = this.onMultiWindowModeChangedListeners.iterator();
        it.getClass();
        while (it.hasNext()) {
            it.next().accept(new androidx.core.app.s(isInMultiWindowMode));
        }
    }

    @Override // android.app.Activity
    @kotlin.d
    public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode) {
        if (this.dispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<androidx.core.util.a> it = this.onPictureInPictureModeChangedListeners.iterator();
        it.getClass();
        while (it.hasNext()) {
            it.next().accept(new f1(isInPictureInPictureMode));
        }
    }

    @Override // androidx.core.view.m
    public void addMenuProvider(@NotNull androidx.core.view.s provider) {
        provider.getClass();
        androidx.core.view.q qVar = this.menuHostHelper;
        qVar.b.add(provider);
        qVar.f9987a.run();
    }

    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(@NotNull androidx.core.view.s provider, @NotNull LifecycleOwner owner, @NotNull Lifecycle.State state) {
        provider.getClass();
        owner.getClass();
        state.getClass();
        androidx.core.view.q qVar = this.menuHostHelper;
        qVar.getClass();
        Lifecycle lifecycle = owner.getLifecycle();
        HashMap map = qVar.f9988c;
        androidx.core.view.p pVar = (androidx.core.view.p) map.remove(provider);
        if (pVar != null) {
            pVar.f9982a.removeObserver(pVar.b);
            pVar.b = null;
        }
        map.put(provider, new androidx.core.view.p(lifecycle, new androidx.core.view.n(qVar, state, provider, 0)));
    }

    public ComponentActivity(int i2) {
        this();
        this.contentLayoutId = i2;
    }
}
