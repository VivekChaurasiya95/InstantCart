package com.fingerprintjs.android.fingerprint.fingerprinting_signals;

import android.os.Build;
import com.fingerprintjs.android.fingerprint.Fingerprinter$Version;
import com.fingerprintjs.android.fingerprint.info_providers.a;
import com.fingerprintjs.android.fingerprint.info_providers.b;
import com.fingerprintjs.android.fingerprint.info_providers.d;
import com.fingerprintjs.android.fingerprint.info_providers.e;
import com.fingerprintjs.android.fingerprint.info_providers.f;
import com.fingerprintjs.android.fingerprint.info_providers.h;
import com.fingerprintjs.android.fingerprint.info_providers.i;
import com.fingerprintjs.android.fingerprint.info_providers.j;
import com.fingerprintjs.android.fingerprint.info_providers.k;
import com.fingerprintjs.android.fingerprint.info_providers.l;
import com.fingerprintjs.android.fingerprint.info_providers.m;
import com.fingerprintjs.android.fingerprint.info_providers.n;
import com.fingerprintjs.android.fingerprint.info_providers.p;
import com.fingerprintjs.android.fingerprint.info_providers.r;
import com.fingerprintjs.android.fingerprint.info_providers.s;
import com.fingerprintjs.android.fingerprint.info_providers.v;
import com.fingerprintjs.android.fingerprint.info_providers.w;
import com.fingerprintjs.android.fingerprint.info_providers.y;
import com.fingerprintjs.android.fingerprint.info_providers.z;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import com.fingerprintjs.android.fingerprint.tools.c;
import com.payu.threeDS2.constants.LoggingConstants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009e\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B{\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010&\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030%0$2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010+R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010,R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010-R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010.R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010/R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00100R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00101R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00102R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00103R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00104R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00105R\u001b\u0010;\u001a\u0002068GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020<8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u00108\u001a\u0004\b>\u0010?R\u001b\u0010E\u001a\u00020A8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u00108\u001a\u0004\bC\u0010DR\u001b\u0010J\u001a\u00020F8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bG\u00108\u001a\u0004\bH\u0010IR\u001b\u0010O\u001a\u00020K8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bL\u00108\u001a\u0004\bM\u0010NR\u001b\u0010T\u001a\u00020P8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bQ\u00108\u001a\u0004\bR\u0010SR\u001b\u0010Y\u001a\u00020U8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bV\u00108\u001a\u0004\bW\u0010XR\u001b\u0010^\u001a\u00020Z8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b[\u00108\u001a\u0004\b\\\u0010]R\u001b\u0010c\u001a\u00020_8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b`\u00108\u001a\u0004\ba\u0010bR\u001b\u0010h\u001a\u00020d8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\be\u00108\u001a\u0004\bf\u0010gR\u001b\u0010m\u001a\u00020i8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bj\u00108\u001a\u0004\bk\u0010lR\u001b\u0010r\u001a\u00020n8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bo\u00108\u001a\u0004\bp\u0010qR\u001b\u0010w\u001a\u00020s8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bt\u00108\u001a\u0004\bu\u0010vR\u001b\u0010|\u001a\u00020x8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\by\u00108\u001a\u0004\bz\u0010{R\u001d\u0010\u0081\u0001\u001a\u00020}8GX\u0086\u0084\u0002¢\u0006\r\n\u0004\b~\u00108\u001a\u0005\b\u007f\u0010\u0080\u0001R \u0010\u0086\u0001\u001a\u00030\u0082\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0083\u0001\u00108\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R \u0010\u008b\u0001\u001a\u00030\u0087\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0088\u0001\u00108\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R \u0010\u0090\u0001\u001a\u00030\u008c\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u008d\u0001\u00108\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R \u0010\u0095\u0001\u001a\u00030\u0091\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0092\u0001\u00108\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R \u0010\u009a\u0001\u001a\u00030\u0096\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0097\u0001\u00108\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R \u0010\u009f\u0001\u001a\u00030\u009b\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u009c\u0001\u00108\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R \u0010¤\u0001\u001a\u00030 \u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b¡\u0001\u00108\u001a\u0006\b¢\u0001\u0010£\u0001R \u0010©\u0001\u001a\u00030¥\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b¦\u0001\u00108\u001a\u0006\b§\u0001\u0010¨\u0001R \u0010®\u0001\u001a\u00030ª\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b«\u0001\u00108\u001a\u0006\b¬\u0001\u0010\u00ad\u0001R \u0010³\u0001\u001a\u00030¯\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b°\u0001\u00108\u001a\u0006\b±\u0001\u0010²\u0001R \u0010¸\u0001\u001a\u00030´\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bµ\u0001\u00108\u001a\u0006\b¶\u0001\u0010·\u0001R \u0010½\u0001\u001a\u00030¹\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bº\u0001\u00108\u001a\u0006\b»\u0001\u0010¼\u0001R \u0010Â\u0001\u001a\u00030¾\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b¿\u0001\u00108\u001a\u0006\bÀ\u0001\u0010Á\u0001R \u0010Ç\u0001\u001a\u00030Ã\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÄ\u0001\u00108\u001a\u0006\bÅ\u0001\u0010Æ\u0001R \u0010Ì\u0001\u001a\u00030È\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÉ\u0001\u00108\u001a\u0006\bÊ\u0001\u0010Ë\u0001R \u0010Ñ\u0001\u001a\u00030Í\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÎ\u0001\u00108\u001a\u0006\bÏ\u0001\u0010Ð\u0001R \u0010Ö\u0001\u001a\u00030Ò\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÓ\u0001\u00108\u001a\u0006\bÔ\u0001\u0010Õ\u0001R \u0010Û\u0001\u001a\u00030×\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bØ\u0001\u00108\u001a\u0006\bÙ\u0001\u0010Ú\u0001R \u0010à\u0001\u001a\u00030Ü\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÝ\u0001\u00108\u001a\u0006\bÞ\u0001\u0010ß\u0001R \u0010å\u0001\u001a\u00030á\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bâ\u0001\u00108\u001a\u0006\bã\u0001\u0010ä\u0001R \u0010ê\u0001\u001a\u00030æ\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bç\u0001\u00108\u001a\u0006\bè\u0001\u0010é\u0001R \u0010ï\u0001\u001a\u00030ë\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bì\u0001\u00108\u001a\u0006\bí\u0001\u0010î\u0001R \u0010ô\u0001\u001a\u00030ð\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bñ\u0001\u00108\u001a\u0006\bò\u0001\u0010ó\u0001R \u0010ù\u0001\u001a\u00030õ\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bö\u0001\u00108\u001a\u0006\b÷\u0001\u0010ø\u0001R \u0010þ\u0001\u001a\u00030ú\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bû\u0001\u00108\u001a\u0006\bü\u0001\u0010ý\u0001R \u0010\u0083\u0002\u001a\u00030ÿ\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0080\u0002\u00108\u001a\u0006\b\u0081\u0002\u0010\u0082\u0002R \u0010\u0088\u0002\u001a\u00030\u0084\u00028GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0085\u0002\u00108\u001a\u0006\b\u0086\u0002\u0010\u0087\u0002R \u0010\u008d\u0002\u001a\u00030\u0089\u00028GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u008a\u0002\u00108\u001a\u0006\b\u008b\u0002\u0010\u008c\u0002R \u0010\u0092\u0002\u001a\u00030\u008e\u00028GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u008f\u0002\u00108\u001a\u0006\b\u0090\u0002\u0010\u0091\u0002R \u0010\u0097\u0002\u001a\u00030\u0093\u00028GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0094\u0002\u00108\u001a\u0006\b\u0095\u0002\u0010\u0096\u0002R \u0010\u009c\u0002\u001a\u00030\u0098\u00028GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0099\u0002\u00108\u001a\u0006\b\u009a\u0002\u0010\u009b\u0002R \u0010\u009f\u0002\u001a\u00030\u009d\u00028GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u009e\u0002\u00108\u001a\u0006\b\u009f\u0002\u0010 \u0002R \u0010¥\u0002\u001a\u00030¡\u00028GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b¢\u0002\u00108\u001a\u0006\b£\u0002\u0010¤\u0002R \u0010ª\u0002\u001a\u00030¦\u00028GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b§\u0002\u00108\u001a\u0006\b¨\u0002\u0010©\u0002R \u0010¯\u0002\u001a\u00030«\u00028GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b¬\u0002\u00108\u001a\u0006\b\u00ad\u0002\u0010®\u0002R \u0010´\u0002\u001a\u00030°\u00028GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b±\u0002\u00108\u001a\u0006\b²\u0002\u0010³\u0002R \u0010¹\u0002\u001a\u00030µ\u00028GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b¶\u0002\u00108\u001a\u0006\b·\u0002\u0010¸\u0002R \u0010¾\u0002\u001a\u00030º\u00028GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b»\u0002\u00108\u001a\u0006\b¼\u0002\u0010½\u0002¨\u0006¿\u0002"}, d2 = {"Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignalsProvider;", "", "Lcom/fingerprintjs/android/fingerprint/info_providers/h;", "cpuInfoProvider", "Lcom/fingerprintjs/android/fingerprint/info_providers/r;", "memInfoProvider", "Lcom/fingerprintjs/android/fingerprint/info_providers/y;", "sensorsDataSource", "Lcom/fingerprintjs/android/fingerprint/info_providers/p;", "inputDeviceDataSource", "Lcom/fingerprintjs/android/fingerprint/info_providers/a;", "batteryInfoProvider", "Lcom/fingerprintjs/android/fingerprint/info_providers/d;", "cameraInfoProvider", "Lcom/fingerprintjs/android/fingerprint/info_providers/n;", "gpuInfoProvider", "Lcom/fingerprintjs/android/fingerprint/info_providers/s;", "osBuildInfoProvider", "Lcom/fingerprintjs/android/fingerprint/info_providers/f;", "codecInfoProvider", "Lcom/fingerprintjs/android/fingerprint/info_providers/k;", "deviceSecurityInfoProvider", "Lcom/fingerprintjs/android/fingerprint/info_providers/v;", "packageManagerDataSource", "Lcom/fingerprintjs/android/fingerprint/info_providers/z;", "settingsDataSource", "Lcom/fingerprintjs/android/fingerprint/info_providers/i;", "devicePersonalizationInfoProvider", "Lcom/fingerprintjs/android/fingerprint/info_providers/m;", "fingerprintSensorInfoProvider", "<init>", "(Lcom/fingerprintjs/android/fingerprint/info_providers/h;Lcom/fingerprintjs/android/fingerprint/info_providers/r;Lcom/fingerprintjs/android/fingerprint/info_providers/y;Lcom/fingerprintjs/android/fingerprint/info_providers/p;Lcom/fingerprintjs/android/fingerprint/info_providers/a;Lcom/fingerprintjs/android/fingerprint/info_providers/d;Lcom/fingerprintjs/android/fingerprint/info_providers/n;Lcom/fingerprintjs/android/fingerprint/info_providers/s;Lcom/fingerprintjs/android/fingerprint/info_providers/f;Lcom/fingerprintjs/android/fingerprint/info_providers/k;Lcom/fingerprintjs/android/fingerprint/info_providers/v;Lcom/fingerprintjs/android/fingerprint/info_providers/z;Lcom/fingerprintjs/android/fingerprint/info_providers/i;Lcom/fingerprintjs/android/fingerprint/info_providers/m;)V", "Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;", LoggingConstants.VERSION_KEY, "Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;", "stabilityLevel", "", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal;", "getSignalsMatching", "(Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)Ljava/util/List;", "Lcom/fingerprintjs/android/fingerprint/info_providers/h;", "Lcom/fingerprintjs/android/fingerprint/info_providers/r;", "Lcom/fingerprintjs/android/fingerprint/info_providers/y;", "Lcom/fingerprintjs/android/fingerprint/info_providers/p;", "Lcom/fingerprintjs/android/fingerprint/info_providers/a;", "Lcom/fingerprintjs/android/fingerprint/info_providers/d;", "Lcom/fingerprintjs/android/fingerprint/info_providers/n;", "Lcom/fingerprintjs/android/fingerprint/info_providers/s;", "Lcom/fingerprintjs/android/fingerprint/info_providers/f;", "Lcom/fingerprintjs/android/fingerprint/info_providers/k;", "Lcom/fingerprintjs/android/fingerprint/info_providers/v;", "Lcom/fingerprintjs/android/fingerprint/info_providers/z;", "Lcom/fingerprintjs/android/fingerprint/info_providers/i;", "Lcom/fingerprintjs/android/fingerprint/info_providers/m;", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ManufacturerNameSignal;", "manufacturerNameSignal$delegate", "Lkotlin/Lazy;", "getManufacturerNameSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ManufacturerNameSignal;", "manufacturerNameSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ModelNameSignal;", "modelNameSignal$delegate", "getModelNameSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ModelNameSignal;", "modelNameSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TotalRamSignal;", "totalRamSignal$delegate", "getTotalRamSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TotalRamSignal;", "totalRamSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TotalInternalStorageSpaceSignal;", "totalInternalStorageSpaceSignal$delegate", "getTotalInternalStorageSpaceSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TotalInternalStorageSpaceSignal;", "totalInternalStorageSpaceSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FreeInternalStorageSpaceSignal;", "freeInternalStorageSpaceSignal$delegate", "getFreeInternalStorageSpaceSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FreeInternalStorageSpaceSignal;", "freeInternalStorageSpaceSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TotalExternalStorageSpaceSignal;", "totalExternalStorageSpaceSignal$delegate", "getTotalExternalStorageSpaceSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TotalExternalStorageSpaceSignal;", "totalExternalStorageSpaceSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FreeExternalStorageSpaceSignal;", "freeExternalStorageSpaceSignal$delegate", "getFreeExternalStorageSpaceSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FreeExternalStorageSpaceSignal;", "freeExternalStorageSpaceSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ProcCpuInfoSignal;", "procCpuInfoSignal$delegate", "getProcCpuInfoSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ProcCpuInfoSignal;", "procCpuInfoSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ProcCpuInfoV2Signal;", "procCpuInfoV2Signal$delegate", "getProcCpuInfoV2Signal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ProcCpuInfoV2Signal;", "procCpuInfoV2Signal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/SensorsSignal;", "sensorsSignal$delegate", "getSensorsSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/SensorsSignal;", "sensorsSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/InputDevicesSignal;", "inputDevicesSignal$delegate", "getInputDevicesSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/InputDevicesSignal;", "inputDevicesSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/InputDevicesV2Signal;", "inputDevicesV2Signal$delegate", "getInputDevicesV2Signal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/InputDevicesV2Signal;", "inputDevicesV2Signal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/BatteryHealthSignal;", "batteryHealthSignal$delegate", "getBatteryHealthSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/BatteryHealthSignal;", "batteryHealthSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/BatteryFullCapacitySignal;", "batteryFullCapacitySignal$delegate", "getBatteryFullCapacitySignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/BatteryFullCapacitySignal;", "batteryFullCapacitySignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/CameraListSignal;", "cameraListSignal$delegate", "getCameraListSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/CameraListSignal;", "cameraListSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/GlesVersionSignal;", "glesVersionSignal$delegate", "getGlesVersionSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/GlesVersionSignal;", "glesVersionSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AbiTypeSignal;", "abiTypeSignal$delegate", "getAbiTypeSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AbiTypeSignal;", "abiTypeSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/CoresCountSignal;", "coresCountSignal$delegate", "getCoresCountSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/CoresCountSignal;", "coresCountSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintSignal;", "fingerprintSignal$delegate", "getFingerprintSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintSignal;", "fingerprintSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AndroidVersionSignal;", "androidVersionSignal$delegate", "getAndroidVersionSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AndroidVersionSignal;", "androidVersionSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/SdkVersionSignal;", "sdkVersionSignal$delegate", "getSdkVersionSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/SdkVersionSignal;", "sdkVersionSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/KernelVersionSignal;", "kernelVersionSignal$delegate", "getKernelVersionSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/KernelVersionSignal;", "kernelVersionSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/EncryptionStatusSignal;", "encryptionStatusSignal$delegate", "getEncryptionStatusSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/EncryptionStatusSignal;", "encryptionStatusSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/CodecListSignal;", "codecListSignal$delegate", "getCodecListSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/CodecListSignal;", "codecListSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/SecurityProvidersSignal;", "securityProvidersSignal$delegate", "getSecurityProvidersSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/SecurityProvidersSignal;", "securityProvidersSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ApplicationsListSignal;", "applicationsListSignal$delegate", "getApplicationsListSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ApplicationsListSignal;", "applicationsListSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ApplicationsDetailedListSignal;", "applicationsDetailedListSignal$delegate", "getApplicationsDetailedListSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ApplicationsDetailedListSignal;", "applicationsDetailedListSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/SystemApplicationsListSignal;", "systemApplicationsListSignal$delegate", "getSystemApplicationsListSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/SystemApplicationsListSignal;", "systemApplicationsListSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AdbEnabledSignal;", "adbEnabledSignal$delegate", "getAdbEnabledSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AdbEnabledSignal;", "adbEnabledSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/DevelopmentSettingsEnabledSignal;", "developmentSettingsEnabledSignal$delegate", "getDevelopmentSettingsEnabledSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/DevelopmentSettingsEnabledSignal;", "developmentSettingsEnabledSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/HttpProxySignal;", "httpProxySignal$delegate", "getHttpProxySignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/HttpProxySignal;", "httpProxySignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TransitionAnimationScaleSignal;", "transitionAnimationScaleSignal$delegate", "getTransitionAnimationScaleSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TransitionAnimationScaleSignal;", "transitionAnimationScaleSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/WindowAnimationScaleSignal;", "windowAnimationScaleSignal$delegate", "getWindowAnimationScaleSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/WindowAnimationScaleSignal;", "windowAnimationScaleSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/DataRoamingEnabledSignal;", "dataRoamingEnabledSignal$delegate", "getDataRoamingEnabledSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/DataRoamingEnabledSignal;", "dataRoamingEnabledSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AccessibilityEnabledSignal;", "accessibilityEnabledSignal$delegate", "getAccessibilityEnabledSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AccessibilityEnabledSignal;", "accessibilityEnabledSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/DefaultInputMethodSignal;", "defaultInputMethodSignal$delegate", "getDefaultInputMethodSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/DefaultInputMethodSignal;", "defaultInputMethodSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/RttCallingModeSignal;", "rttCallingModeSignal$delegate", "getRttCallingModeSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/RttCallingModeSignal;", "rttCallingModeSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TouchExplorationEnabledSignal;", "touchExplorationEnabledSignal$delegate", "getTouchExplorationEnabledSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TouchExplorationEnabledSignal;", "touchExplorationEnabledSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AlarmAlertPathSignal;", "alarmAlertPathSignal$delegate", "getAlarmAlertPathSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AlarmAlertPathSignal;", "alarmAlertPathSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/DateFormatSignal;", "dateFormatSignal$delegate", "getDateFormatSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/DateFormatSignal;", "dateFormatSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/EndButtonBehaviourSignal;", "endButtonBehaviourSignal$delegate", "getEndButtonBehaviourSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/EndButtonBehaviourSignal;", "endButtonBehaviourSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FontScaleSignal;", "fontScaleSignal$delegate", "getFontScaleSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FontScaleSignal;", "fontScaleSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ScreenOffTimeoutSignal;", "screenOffTimeoutSignal$delegate", "getScreenOffTimeoutSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ScreenOffTimeoutSignal;", "screenOffTimeoutSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TextAutoReplaceEnabledSignal;", "textAutoReplaceEnabledSignal$delegate", "getTextAutoReplaceEnabledSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TextAutoReplaceEnabledSignal;", "textAutoReplaceEnabledSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TextAutoPunctuateSignal;", "textAutoPunctuateSignal$delegate", "getTextAutoPunctuateSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TextAutoPunctuateSignal;", "textAutoPunctuateSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/Time12Or24Signal;", "time12Or24Signal$delegate", "getTime12Or24Signal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/Time12Or24Signal;", "time12Or24Signal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/IsPinSecurityEnabledSignal;", "isPinSecurityEnabledSignal$delegate", "isPinSecurityEnabledSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/IsPinSecurityEnabledSignal;", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintSensorStatusSignal;", "fingerprintSensorStatusSignal$delegate", "getFingerprintSensorStatusSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintSensorStatusSignal;", "fingerprintSensorStatusSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/RingtoneSourceSignal;", "ringtoneSourceSignal$delegate", "getRingtoneSourceSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/RingtoneSourceSignal;", "ringtoneSourceSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AvailableLocalesSignal;", "availableLocalesSignal$delegate", "getAvailableLocalesSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AvailableLocalesSignal;", "availableLocalesSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/RegionCountrySignal;", "regionCountrySignal$delegate", "getRegionCountrySignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/RegionCountrySignal;", "regionCountrySignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/DefaultLanguageSignal;", "defaultLanguageSignal$delegate", "getDefaultLanguageSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/DefaultLanguageSignal;", "defaultLanguageSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TimezoneSignal;", "timezoneSignal$delegate", "getTimezoneSignal", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TimezoneSignal;", "timezoneSignal", "fingerprint_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FingerprintingSignalsProvider {

    /* JADX INFO: renamed from: abiTypeSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy abiTypeSignal;

    /* JADX INFO: renamed from: accessibilityEnabledSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy accessibilityEnabledSignal;

    /* JADX INFO: renamed from: adbEnabledSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy adbEnabledSignal;

    /* JADX INFO: renamed from: alarmAlertPathSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy alarmAlertPathSignal;

    /* JADX INFO: renamed from: androidVersionSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy androidVersionSignal;

    /* JADX INFO: renamed from: applicationsDetailedListSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy applicationsDetailedListSignal;

    /* JADX INFO: renamed from: applicationsListSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy applicationsListSignal;

    /* JADX INFO: renamed from: availableLocalesSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy availableLocalesSignal;

    /* JADX INFO: renamed from: batteryFullCapacitySignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy batteryFullCapacitySignal;

    /* JADX INFO: renamed from: batteryHealthSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy batteryHealthSignal;

    @NotNull
    private final a batteryInfoProvider;

    @NotNull
    private final d cameraInfoProvider;

    /* JADX INFO: renamed from: cameraListSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cameraListSignal;
    private final f codecInfoProvider;

    /* JADX INFO: renamed from: codecListSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy codecListSignal;

    /* JADX INFO: renamed from: coresCountSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy coresCountSignal;

    @NotNull
    private final h cpuInfoProvider;

    /* JADX INFO: renamed from: dataRoamingEnabledSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dataRoamingEnabledSignal;

    /* JADX INFO: renamed from: dateFormatSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dateFormatSignal;

    /* JADX INFO: renamed from: defaultInputMethodSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy defaultInputMethodSignal;

    /* JADX INFO: renamed from: defaultLanguageSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy defaultLanguageSignal;

    /* JADX INFO: renamed from: developmentSettingsEnabledSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy developmentSettingsEnabledSignal;

    @NotNull
    private final i devicePersonalizationInfoProvider;

    @NotNull
    private final k deviceSecurityInfoProvider;

    /* JADX INFO: renamed from: encryptionStatusSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy encryptionStatusSignal;

    /* JADX INFO: renamed from: endButtonBehaviourSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy endButtonBehaviourSignal;

    @NotNull
    private final m fingerprintSensorInfoProvider;

    /* JADX INFO: renamed from: fingerprintSensorStatusSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy fingerprintSensorStatusSignal;

    /* JADX INFO: renamed from: fingerprintSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy fingerprintSignal;

    /* JADX INFO: renamed from: fontScaleSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy fontScaleSignal;

    /* JADX INFO: renamed from: freeExternalStorageSpaceSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy freeExternalStorageSpaceSignal;

    /* JADX INFO: renamed from: freeInternalStorageSpaceSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy freeInternalStorageSpaceSignal;

    /* JADX INFO: renamed from: glesVersionSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy glesVersionSignal;

    @NotNull
    private final n gpuInfoProvider;

    /* JADX INFO: renamed from: httpProxySignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy httpProxySignal;

    @NotNull
    private final p inputDeviceDataSource;

    /* JADX INFO: renamed from: inputDevicesSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy inputDevicesSignal;

    /* JADX INFO: renamed from: inputDevicesV2Signal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy inputDevicesV2Signal;

    /* JADX INFO: renamed from: isPinSecurityEnabledSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isPinSecurityEnabledSignal;

    /* JADX INFO: renamed from: kernelVersionSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy kernelVersionSignal;

    /* JADX INFO: renamed from: manufacturerNameSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy manufacturerNameSignal;

    @NotNull
    private final r memInfoProvider;

    /* JADX INFO: renamed from: modelNameSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy modelNameSignal;

    @NotNull
    private final s osBuildInfoProvider;

    @NotNull
    private final v packageManagerDataSource;

    /* JADX INFO: renamed from: procCpuInfoSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy procCpuInfoSignal;

    /* JADX INFO: renamed from: procCpuInfoV2Signal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy procCpuInfoV2Signal;

    /* JADX INFO: renamed from: regionCountrySignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy regionCountrySignal;

    /* JADX INFO: renamed from: ringtoneSourceSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy ringtoneSourceSignal;

    /* JADX INFO: renamed from: rttCallingModeSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy rttCallingModeSignal;

    /* JADX INFO: renamed from: screenOffTimeoutSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy screenOffTimeoutSignal;

    /* JADX INFO: renamed from: sdkVersionSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sdkVersionSignal;

    /* JADX INFO: renamed from: securityProvidersSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy securityProvidersSignal;

    @NotNull
    private final y sensorsDataSource;

    /* JADX INFO: renamed from: sensorsSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sensorsSignal;

    @NotNull
    private final z settingsDataSource;

    /* JADX INFO: renamed from: systemApplicationsListSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy systemApplicationsListSignal;

    /* JADX INFO: renamed from: textAutoPunctuateSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy textAutoPunctuateSignal;

    /* JADX INFO: renamed from: textAutoReplaceEnabledSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy textAutoReplaceEnabledSignal;

    /* JADX INFO: renamed from: time12Or24Signal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy time12Or24Signal;

    /* JADX INFO: renamed from: timezoneSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy timezoneSignal;

    /* JADX INFO: renamed from: totalExternalStorageSpaceSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy totalExternalStorageSpaceSignal;

    /* JADX INFO: renamed from: totalInternalStorageSpaceSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy totalInternalStorageSpaceSignal;

    /* JADX INFO: renamed from: totalRamSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy totalRamSignal;

    /* JADX INFO: renamed from: touchExplorationEnabledSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy touchExplorationEnabledSignal;

    /* JADX INFO: renamed from: transitionAnimationScaleSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy transitionAnimationScaleSignal;

    /* JADX INFO: renamed from: windowAnimationScaleSignal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy windowAnimationScaleSignal;

    public FingerprintingSignalsProvider(@NotNull h hVar, @NotNull r rVar, @NotNull y yVar, @NotNull p pVar, @NotNull a aVar, @NotNull d dVar, @NotNull n nVar, @NotNull s sVar, f fVar, @NotNull k kVar, @NotNull v vVar, @NotNull z zVar, @NotNull i iVar, @NotNull m mVar) {
        hVar.getClass();
        rVar.getClass();
        yVar.getClass();
        pVar.getClass();
        aVar.getClass();
        dVar.getClass();
        nVar.getClass();
        sVar.getClass();
        kVar.getClass();
        vVar.getClass();
        zVar.getClass();
        iVar.getClass();
        mVar.getClass();
        this.cpuInfoProvider = hVar;
        this.memInfoProvider = rVar;
        this.sensorsDataSource = yVar;
        this.inputDeviceDataSource = pVar;
        this.batteryInfoProvider = aVar;
        this.cameraInfoProvider = dVar;
        this.gpuInfoProvider = nVar;
        this.osBuildInfoProvider = sVar;
        this.codecInfoProvider = fVar;
        this.deviceSecurityInfoProvider = kVar;
        this.packageManagerDataSource = vVar;
        this.settingsDataSource = zVar;
        this.devicePersonalizationInfoProvider = iVar;
        this.fingerprintSensorInfoProvider = mVar;
        this.manufacturerNameSignal = LazyKt.lazy(new Function0<ManufacturerNameSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$manufacturerNameSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ManufacturerNameSignal invoke() {
                return new ManufacturerNameSignal(((e) this.this$0.osBuildInfoProvider).i());
            }
        });
        this.modelNameSignal = LazyKt.lazy(new Function0<ModelNameSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$modelNameSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ModelNameSignal invoke() {
                return new ModelNameSignal(((e) this.this$0.osBuildInfoProvider).j());
            }
        });
        this.totalRamSignal = LazyKt.lazy(new Function0<TotalRamSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$totalRamSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TotalRamSignal invoke() {
                return new TotalRamSignal(((j) this.this$0.memInfoProvider).j());
            }
        });
        this.totalInternalStorageSpaceSignal = LazyKt.lazy(new Function0<TotalInternalStorageSpaceSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$totalInternalStorageSpaceSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TotalInternalStorageSpaceSignal invoke() {
                return new TotalInternalStorageSpaceSignal(((j) this.this$0.memInfoProvider).i());
            }
        });
        this.freeInternalStorageSpaceSignal = LazyKt.lazy(new Function0<FreeInternalStorageSpaceSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$freeInternalStorageSpaceSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final FreeInternalStorageSpaceSignal invoke() {
                return new FreeInternalStorageSpaceSignal(((j) this.this$0.memInfoProvider).d());
            }
        });
        this.totalExternalStorageSpaceSignal = LazyKt.lazy(new Function0<TotalExternalStorageSpaceSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$totalExternalStorageSpaceSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TotalExternalStorageSpaceSignal invoke() {
                return new TotalExternalStorageSpaceSignal(((j) this.this$0.memInfoProvider).h());
            }
        });
        this.freeExternalStorageSpaceSignal = LazyKt.lazy(new Function0<FreeExternalStorageSpaceSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$freeExternalStorageSpaceSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final FreeExternalStorageSpaceSignal invoke() {
                return new FreeExternalStorageSpaceSignal(((j) this.this$0.memInfoProvider).c());
            }
        });
        this.procCpuInfoSignal = LazyKt.lazy(new Function0<ProcCpuInfoSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$procCpuInfoSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ProcCpuInfoSignal invoke() {
                return new ProcCpuInfoSignal(((e) this.this$0.cpuInfoProvider).d());
            }
        });
        this.procCpuInfoV2Signal = LazyKt.lazy(new Function0<ProcCpuInfoV2Signal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$procCpuInfoV2Signal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ProcCpuInfoV2Signal invoke() {
                return new ProcCpuInfoV2Signal(((e) this.this$0.cpuInfoProvider).e());
            }
        });
        this.sensorsSignal = LazyKt.lazy(new Function0<SensorsSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$sensorsSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SensorsSignal invoke() {
                return new SensorsSignal(((b) this.this$0.sensorsDataSource).j());
            }
        });
        this.inputDevicesSignal = LazyKt.lazy(new Function0<InputDevicesSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$inputDevicesSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InputDevicesSignal invoke() {
                return new InputDevicesSignal(((b) this.this$0.inputDeviceDataSource).g());
            }
        });
        this.inputDevicesV2Signal = LazyKt.lazy(new Function0<InputDevicesV2Signal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$inputDevicesV2Signal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InputDevicesV2Signal invoke() {
                return new InputDevicesV2Signal(((b) this.this$0.inputDeviceDataSource).g());
            }
        });
        this.batteryHealthSignal = LazyKt.lazy(new Function0<BatteryHealthSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$batteryHealthSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final BatteryHealthSignal invoke() {
                return new BatteryHealthSignal(((b) this.this$0.batteryInfoProvider).a());
            }
        });
        this.batteryFullCapacitySignal = LazyKt.lazy(new Function0<BatteryFullCapacitySignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$batteryFullCapacitySignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final BatteryFullCapacitySignal invoke() {
                return new BatteryFullCapacitySignal(((b) this.this$0.batteryInfoProvider).b());
            }
        });
        this.cameraListSignal = LazyKt.lazy(new Function0<CameraListSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$cameraListSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CameraListSignal invoke() {
                return new CameraListSignal(((e) this.this$0.cameraInfoProvider).g());
            }
        });
        this.glesVersionSignal = LazyKt.lazy(new Function0<GlesVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$glesVersionSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final GlesVersionSignal invoke() {
                return new GlesVersionSignal(((b) this.this$0.gpuInfoProvider).i());
            }
        });
        this.abiTypeSignal = LazyKt.lazy(new Function0<AbiTypeSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$abiTypeSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbiTypeSignal invoke() {
                return new AbiTypeSignal(((e) this.this$0.cpuInfoProvider).a());
            }
        });
        this.coresCountSignal = LazyKt.lazy(new Function0<CoresCountSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$coresCountSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CoresCountSignal invoke() {
                return new CoresCountSignal(((e) this.this$0.cpuInfoProvider).c());
            }
        });
        this.fingerprintSignal = LazyKt.lazy(new Function0<FingerprintSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$fingerprintSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final FingerprintSignal invoke() {
                return new FingerprintSignal(((e) this.this$0.osBuildInfoProvider).f());
            }
        });
        this.androidVersionSignal = LazyKt.lazy(new Function0<AndroidVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$androidVersionSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AndroidVersionSignal invoke() {
                return new AndroidVersionSignal(((e) this.this$0.osBuildInfoProvider).b());
            }
        });
        this.sdkVersionSignal = LazyKt.lazy(new Function0<SdkVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$sdkVersionSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SdkVersionSignal invoke() {
                return new SdkVersionSignal(((e) this.this$0.osBuildInfoProvider).k());
            }
        });
        this.kernelVersionSignal = LazyKt.lazy(new Function0<KernelVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$kernelVersionSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final KernelVersionSignal invoke() {
                return new KernelVersionSignal(((e) this.this$0.osBuildInfoProvider).h());
            }
        });
        this.encryptionStatusSignal = LazyKt.lazy(new Function0<EncryptionStatusSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$encryptionStatusSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final EncryptionStatusSignal invoke() {
                return new EncryptionStatusSignal(((l) this.this$0.deviceSecurityInfoProvider).a());
            }
        });
        this.codecListSignal = LazyKt.lazy(new Function0<CodecListSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$codecListSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CodecListSignal invoke() {
                List listC;
                f fVar2 = this.this$0.codecInfoProvider;
                if (fVar2 == null || (listC = ((b) fVar2).c()) == null) {
                    listC = EmptyList.f87280a;
                }
                return new CodecListSignal(listC);
            }
        });
        this.securityProvidersSignal = LazyKt.lazy(new Function0<SecurityProvidersSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$securityProvidersSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SecurityProvidersSignal invoke() {
                return new SecurityProvidersSignal(((l) this.this$0.deviceSecurityInfoProvider).c());
            }
        });
        this.applicationsListSignal = LazyKt.lazy(new Function0<ApplicationsListSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$applicationsListSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ApplicationsListSignal invoke() {
                return new ApplicationsListSignal(((w) this.this$0.packageManagerDataSource).b());
            }
        });
        this.applicationsDetailedListSignal = LazyKt.lazy(new Function0<ApplicationsDetailedListSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$applicationsDetailedListSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ApplicationsDetailedListSignal invoke() {
                return new ApplicationsDetailedListSignal(((w) this.this$0.packageManagerDataSource).c());
            }
        });
        this.systemApplicationsListSignal = LazyKt.lazy(new Function0<SystemApplicationsListSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$systemApplicationsListSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SystemApplicationsListSignal invoke() {
                return new SystemApplicationsListSignal(((w) this.this$0.packageManagerDataSource).d());
            }
        });
        this.adbEnabledSignal = LazyKt.lazy(new Function0<AdbEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$adbEnabledSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AdbEnabledSignal invoke() {
                return new AdbEnabledSignal(((b) this.this$0.settingsDataSource).d("adb_enabled"));
            }
        });
        this.developmentSettingsEnabledSignal = LazyKt.lazy(new Function0<DevelopmentSettingsEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$developmentSettingsEnabledSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DevelopmentSettingsEnabledSignal invoke() {
                return new DevelopmentSettingsEnabledSignal(((b) this.this$0.settingsDataSource).d("development_settings_enabled"));
            }
        });
        this.httpProxySignal = LazyKt.lazy(new Function0<HttpProxySignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$httpProxySignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final HttpProxySignal invoke() {
                return new HttpProxySignal(((b) this.this$0.settingsDataSource).d("http_proxy"));
            }
        });
        this.transitionAnimationScaleSignal = LazyKt.lazy(new Function0<TransitionAnimationScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$transitionAnimationScaleSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TransitionAnimationScaleSignal invoke() {
                return new TransitionAnimationScaleSignal(((b) this.this$0.settingsDataSource).d("transition_animation_scale"));
            }
        });
        this.windowAnimationScaleSignal = LazyKt.lazy(new Function0<WindowAnimationScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$windowAnimationScaleSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WindowAnimationScaleSignal invoke() {
                return new WindowAnimationScaleSignal(((b) this.this$0.settingsDataSource).d("window_animation_scale"));
            }
        });
        this.dataRoamingEnabledSignal = LazyKt.lazy(new Function0<DataRoamingEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$dataRoamingEnabledSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DataRoamingEnabledSignal invoke() {
                return new DataRoamingEnabledSignal(((b) this.this$0.settingsDataSource).d("data_roaming"));
            }
        });
        this.accessibilityEnabledSignal = LazyKt.lazy(new Function0<AccessibilityEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$accessibilityEnabledSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AccessibilityEnabledSignal invoke() {
                return new AccessibilityEnabledSignal(((b) this.this$0.settingsDataSource).e("accessibility_enabled"));
            }
        });
        this.defaultInputMethodSignal = LazyKt.lazy(new Function0<DefaultInputMethodSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$defaultInputMethodSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DefaultInputMethodSignal invoke() {
                return new DefaultInputMethodSignal(((b) this.this$0.settingsDataSource).e("default_input_method"));
            }
        });
        this.rttCallingModeSignal = LazyKt.lazy(new Function0<RttCallingModeSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$rttCallingModeSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final RttCallingModeSignal invoke() {
                String strE;
                b bVar = (b) this.this$0.settingsDataSource;
                if (Build.VERSION.SDK_INT >= 28) {
                    strE = bVar.e("rtt_calling_mode");
                } else {
                    bVar.getClass();
                    strE = "";
                }
                return new RttCallingModeSignal(strE);
            }
        });
        this.touchExplorationEnabledSignal = LazyKt.lazy(new Function0<TouchExplorationEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$touchExplorationEnabledSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TouchExplorationEnabledSignal invoke() {
                return new TouchExplorationEnabledSignal(((b) this.this$0.settingsDataSource).e("touch_exploration_enabled"));
            }
        });
        this.alarmAlertPathSignal = LazyKt.lazy(new Function0<AlarmAlertPathSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$alarmAlertPathSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AlarmAlertPathSignal invoke() {
                return new AlarmAlertPathSignal(((b) this.this$0.settingsDataSource).f("alarm_alert"));
            }
        });
        this.dateFormatSignal = LazyKt.lazy(new Function0<DateFormatSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$dateFormatSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DateFormatSignal invoke() {
                return new DateFormatSignal(((b) this.this$0.settingsDataSource).f("date_format"));
            }
        });
        this.endButtonBehaviourSignal = LazyKt.lazy(new Function0<EndButtonBehaviourSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$endButtonBehaviourSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final EndButtonBehaviourSignal invoke() {
                return new EndButtonBehaviourSignal(((b) this.this$0.settingsDataSource).f("end_button_behavior"));
            }
        });
        this.fontScaleSignal = LazyKt.lazy(new Function0<FontScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$fontScaleSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final FontScaleSignal invoke() {
                return new FontScaleSignal(((b) this.this$0.settingsDataSource).f("font_scale"));
            }
        });
        this.screenOffTimeoutSignal = LazyKt.lazy(new Function0<ScreenOffTimeoutSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$screenOffTimeoutSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ScreenOffTimeoutSignal invoke() {
                return new ScreenOffTimeoutSignal(((b) this.this$0.settingsDataSource).f("screen_off_timeout"));
            }
        });
        this.textAutoReplaceEnabledSignal = LazyKt.lazy(new Function0<TextAutoReplaceEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$textAutoReplaceEnabledSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TextAutoReplaceEnabledSignal invoke() {
                return new TextAutoReplaceEnabledSignal(((b) this.this$0.settingsDataSource).f("auto_replace"));
            }
        });
        this.textAutoPunctuateSignal = LazyKt.lazy(new Function0<TextAutoPunctuateSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$textAutoPunctuateSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TextAutoPunctuateSignal invoke() {
                return new TextAutoPunctuateSignal(((b) this.this$0.settingsDataSource).f("auto_punctuate"));
            }
        });
        this.time12Or24Signal = LazyKt.lazy(new Function0<Time12Or24Signal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$time12Or24Signal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Time12Or24Signal invoke() {
                return new Time12Or24Signal(((b) this.this$0.settingsDataSource).f("time_12_24"));
            }
        });
        this.isPinSecurityEnabledSignal = LazyKt.lazy(new Function0<IsPinSecurityEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider.isPinSecurityEnabledSignal.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final IsPinSecurityEnabledSignal invoke() {
                return new IsPinSecurityEnabledSignal(((l) FingerprintingSignalsProvider.this.deviceSecurityInfoProvider).b());
            }
        });
        this.fingerprintSensorStatusSignal = LazyKt.lazy(new Function0<FingerprintSensorStatusSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$fingerprintSensorStatusSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final FingerprintSensorStatusSignal invoke() {
                return new FingerprintSensorStatusSignal(((b) this.this$0.fingerprintSensorInfoProvider).h().getStringDescription());
            }
        });
        this.ringtoneSourceSignal = LazyKt.lazy(new Function0<RingtoneSourceSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$ringtoneSourceSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final RingtoneSourceSignal invoke() {
                return new RingtoneSourceSignal(((j) this.this$0.devicePersonalizationInfoProvider).f());
            }
        });
        this.availableLocalesSignal = LazyKt.lazy(new Function0<AvailableLocalesSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$availableLocalesSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AvailableLocalesSignal invoke() {
                return new AvailableLocalesSignal(x.S(((j) this.this$0.devicePersonalizationInfoProvider).a()));
            }
        });
        this.regionCountrySignal = LazyKt.lazy(new Function0<RegionCountrySignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$regionCountrySignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final RegionCountrySignal invoke() {
                return new RegionCountrySignal(((j) this.this$0.devicePersonalizationInfoProvider).e());
            }
        });
        this.defaultLanguageSignal = LazyKt.lazy(new Function0<DefaultLanguageSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$defaultLanguageSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DefaultLanguageSignal invoke() {
                return new DefaultLanguageSignal(((j) this.this$0.devicePersonalizationInfoProvider).b());
            }
        });
        this.timezoneSignal = LazyKt.lazy(new Function0<TimezoneSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$timezoneSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TimezoneSignal invoke() {
                return new TimezoneSignal(((j) this.this$0.devicePersonalizationInfoProvider).g());
            }
        });
    }

    @NotNull
    public final AbiTypeSignal getAbiTypeSignal() {
        return (AbiTypeSignal) this.abiTypeSignal.getF87262a();
    }

    @NotNull
    public final AccessibilityEnabledSignal getAccessibilityEnabledSignal() {
        return (AccessibilityEnabledSignal) this.accessibilityEnabledSignal.getF87262a();
    }

    @NotNull
    public final AdbEnabledSignal getAdbEnabledSignal() {
        return (AdbEnabledSignal) this.adbEnabledSignal.getF87262a();
    }

    @NotNull
    public final AlarmAlertPathSignal getAlarmAlertPathSignal() {
        return (AlarmAlertPathSignal) this.alarmAlertPathSignal.getF87262a();
    }

    @NotNull
    public final AndroidVersionSignal getAndroidVersionSignal() {
        return (AndroidVersionSignal) this.androidVersionSignal.getF87262a();
    }

    @NotNull
    public final ApplicationsDetailedListSignal getApplicationsDetailedListSignal() {
        return (ApplicationsDetailedListSignal) this.applicationsDetailedListSignal.getF87262a();
    }

    @NotNull
    public final ApplicationsListSignal getApplicationsListSignal() {
        return (ApplicationsListSignal) this.applicationsListSignal.getF87262a();
    }

    @NotNull
    public final AvailableLocalesSignal getAvailableLocalesSignal() {
        return (AvailableLocalesSignal) this.availableLocalesSignal.getF87262a();
    }

    @NotNull
    public final BatteryFullCapacitySignal getBatteryFullCapacitySignal() {
        return (BatteryFullCapacitySignal) this.batteryFullCapacitySignal.getF87262a();
    }

    @NotNull
    public final BatteryHealthSignal getBatteryHealthSignal() {
        return (BatteryHealthSignal) this.batteryHealthSignal.getF87262a();
    }

    @NotNull
    public final CameraListSignal getCameraListSignal() {
        return (CameraListSignal) this.cameraListSignal.getF87262a();
    }

    @NotNull
    public final CodecListSignal getCodecListSignal() {
        return (CodecListSignal) this.codecListSignal.getF87262a();
    }

    @NotNull
    public final CoresCountSignal getCoresCountSignal() {
        return (CoresCountSignal) this.coresCountSignal.getF87262a();
    }

    @NotNull
    public final DataRoamingEnabledSignal getDataRoamingEnabledSignal() {
        return (DataRoamingEnabledSignal) this.dataRoamingEnabledSignal.getF87262a();
    }

    @NotNull
    public final DateFormatSignal getDateFormatSignal() {
        return (DateFormatSignal) this.dateFormatSignal.getF87262a();
    }

    @NotNull
    public final DefaultInputMethodSignal getDefaultInputMethodSignal() {
        return (DefaultInputMethodSignal) this.defaultInputMethodSignal.getF87262a();
    }

    @NotNull
    public final DefaultLanguageSignal getDefaultLanguageSignal() {
        return (DefaultLanguageSignal) this.defaultLanguageSignal.getF87262a();
    }

    @NotNull
    public final DevelopmentSettingsEnabledSignal getDevelopmentSettingsEnabledSignal() {
        return (DevelopmentSettingsEnabledSignal) this.developmentSettingsEnabledSignal.getF87262a();
    }

    @NotNull
    public final EncryptionStatusSignal getEncryptionStatusSignal() {
        return (EncryptionStatusSignal) this.encryptionStatusSignal.getF87262a();
    }

    @NotNull
    public final EndButtonBehaviourSignal getEndButtonBehaviourSignal() {
        return (EndButtonBehaviourSignal) this.endButtonBehaviourSignal.getF87262a();
    }

    @NotNull
    public final FingerprintSensorStatusSignal getFingerprintSensorStatusSignal() {
        return (FingerprintSensorStatusSignal) this.fingerprintSensorStatusSignal.getF87262a();
    }

    @NotNull
    public final FingerprintSignal getFingerprintSignal() {
        return (FingerprintSignal) this.fingerprintSignal.getF87262a();
    }

    @NotNull
    public final FontScaleSignal getFontScaleSignal() {
        return (FontScaleSignal) this.fontScaleSignal.getF87262a();
    }

    @NotNull
    public final FreeExternalStorageSpaceSignal getFreeExternalStorageSpaceSignal() {
        return (FreeExternalStorageSpaceSignal) this.freeExternalStorageSpaceSignal.getF87262a();
    }

    @NotNull
    public final FreeInternalStorageSpaceSignal getFreeInternalStorageSpaceSignal() {
        return (FreeInternalStorageSpaceSignal) this.freeInternalStorageSpaceSignal.getF87262a();
    }

    @NotNull
    public final GlesVersionSignal getGlesVersionSignal() {
        return (GlesVersionSignal) this.glesVersionSignal.getF87262a();
    }

    @NotNull
    public final HttpProxySignal getHttpProxySignal() {
        return (HttpProxySignal) this.httpProxySignal.getF87262a();
    }

    @NotNull
    public final InputDevicesSignal getInputDevicesSignal() {
        return (InputDevicesSignal) this.inputDevicesSignal.getF87262a();
    }

    @NotNull
    public final InputDevicesV2Signal getInputDevicesV2Signal() {
        return (InputDevicesV2Signal) this.inputDevicesV2Signal.getF87262a();
    }

    @NotNull
    public final KernelVersionSignal getKernelVersionSignal() {
        return (KernelVersionSignal) this.kernelVersionSignal.getF87262a();
    }

    @NotNull
    public final ManufacturerNameSignal getManufacturerNameSignal() {
        return (ManufacturerNameSignal) this.manufacturerNameSignal.getF87262a();
    }

    @NotNull
    public final ModelNameSignal getModelNameSignal() {
        return (ModelNameSignal) this.modelNameSignal.getF87262a();
    }

    @NotNull
    public final ProcCpuInfoSignal getProcCpuInfoSignal() {
        return (ProcCpuInfoSignal) this.procCpuInfoSignal.getF87262a();
    }

    @NotNull
    public final ProcCpuInfoV2Signal getProcCpuInfoV2Signal() {
        return (ProcCpuInfoV2Signal) this.procCpuInfoV2Signal.getF87262a();
    }

    @NotNull
    public final RegionCountrySignal getRegionCountrySignal() {
        return (RegionCountrySignal) this.regionCountrySignal.getF87262a();
    }

    @NotNull
    public final RingtoneSourceSignal getRingtoneSourceSignal() {
        return (RingtoneSourceSignal) this.ringtoneSourceSignal.getF87262a();
    }

    @NotNull
    public final RttCallingModeSignal getRttCallingModeSignal() {
        return (RttCallingModeSignal) this.rttCallingModeSignal.getF87262a();
    }

    @NotNull
    public final ScreenOffTimeoutSignal getScreenOffTimeoutSignal() {
        return (ScreenOffTimeoutSignal) this.screenOffTimeoutSignal.getF87262a();
    }

    @NotNull
    public final SdkVersionSignal getSdkVersionSignal() {
        return (SdkVersionSignal) this.sdkVersionSignal.getF87262a();
    }

    @NotNull
    public final SecurityProvidersSignal getSecurityProvidersSignal() {
        return (SecurityProvidersSignal) this.securityProvidersSignal.getF87262a();
    }

    @NotNull
    public final SensorsSignal getSensorsSignal() {
        return (SensorsSignal) this.sensorsSignal.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0459  */
    @NotNull
    public final List<FingerprintingSignal<?>> getSignalsMatching(@NotNull Fingerprinter$Version version, @NotNull StabilityLevel stabilityLevel) {
        FingerprintingSignal fingerprintingSignal;
        version.getClass();
        stabilityLevel.getClass();
        final List<Pair> listJ = a0.j(new Pair(ManufacturerNameSignal.INSTANCE.getInfo(), new Function0<ManufacturerNameSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ManufacturerNameSignal invoke() {
                return this.this$0.getManufacturerNameSignal();
            }
        }), new Pair(ModelNameSignal.INSTANCE.getInfo(), new Function0<ModelNameSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ModelNameSignal invoke() {
                return this.this$0.getModelNameSignal();
            }
        }), new Pair(TotalRamSignal.INSTANCE.getInfo(), new Function0<TotalRamSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TotalRamSignal invoke() {
                return this.this$0.getTotalRamSignal();
            }
        }), new Pair(TotalInternalStorageSpaceSignal.INSTANCE.getInfo(), new Function0<TotalInternalStorageSpaceSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TotalInternalStorageSpaceSignal invoke() {
                return this.this$0.getTotalInternalStorageSpaceSignal();
            }
        }), new Pair(ProcCpuInfoSignal.INSTANCE.getInfo(), new Function0<ProcCpuInfoSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ProcCpuInfoSignal invoke() {
                return this.this$0.getProcCpuInfoSignal();
            }
        }), new Pair(ProcCpuInfoV2Signal.INSTANCE.getInfo(), new Function0<ProcCpuInfoV2Signal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ProcCpuInfoV2Signal invoke() {
                return this.this$0.getProcCpuInfoV2Signal();
            }
        }), new Pair(SensorsSignal.INSTANCE.getInfo(), new Function0<SensorsSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$7
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SensorsSignal invoke() {
                return this.this$0.getSensorsSignal();
            }
        }), new Pair(InputDevicesSignal.INSTANCE.getInfo(), new Function0<InputDevicesSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$8
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InputDevicesSignal invoke() {
                return this.this$0.getInputDevicesSignal();
            }
        }), new Pair(InputDevicesV2Signal.INSTANCE.getInfo(), new Function0<InputDevicesV2Signal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$9
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InputDevicesV2Signal invoke() {
                return this.this$0.getInputDevicesV2Signal();
            }
        }), new Pair(BatteryHealthSignal.INSTANCE.getInfo(), new Function0<BatteryHealthSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$10
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final BatteryHealthSignal invoke() {
                return this.this$0.getBatteryHealthSignal();
            }
        }), new Pair(BatteryFullCapacitySignal.INSTANCE.getInfo(), new Function0<BatteryFullCapacitySignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$11
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final BatteryFullCapacitySignal invoke() {
                return this.this$0.getBatteryFullCapacitySignal();
            }
        }), new Pair(CameraListSignal.INSTANCE.getInfo(), new Function0<CameraListSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$12
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CameraListSignal invoke() {
                return this.this$0.getCameraListSignal();
            }
        }), new Pair(GlesVersionSignal.INSTANCE.getInfo(), new Function0<GlesVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$13
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final GlesVersionSignal invoke() {
                return this.this$0.getGlesVersionSignal();
            }
        }), new Pair(AbiTypeSignal.INSTANCE.getInfo(), new Function0<AbiTypeSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$14
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbiTypeSignal invoke() {
                return this.this$0.getAbiTypeSignal();
            }
        }), new Pair(CoresCountSignal.INSTANCE.getInfo(), new Function0<CoresCountSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$15
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CoresCountSignal invoke() {
                return this.this$0.getCoresCountSignal();
            }
        }), new Pair(FingerprintSignal.INSTANCE.getInfo(), new Function0<FingerprintSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$16
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final FingerprintSignal invoke() {
                return this.this$0.getFingerprintSignal();
            }
        }), new Pair(AndroidVersionSignal.INSTANCE.getInfo(), new Function0<AndroidVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$17
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AndroidVersionSignal invoke() {
                return this.this$0.getAndroidVersionSignal();
            }
        }), new Pair(SdkVersionSignal.INSTANCE.getInfo(), new Function0<SdkVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$18
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SdkVersionSignal invoke() {
                return this.this$0.getSdkVersionSignal();
            }
        }), new Pair(KernelVersionSignal.INSTANCE.getInfo(), new Function0<KernelVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$19
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final KernelVersionSignal invoke() {
                return this.this$0.getKernelVersionSignal();
            }
        }), new Pair(EncryptionStatusSignal.INSTANCE.getInfo(), new Function0<EncryptionStatusSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$20
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final EncryptionStatusSignal invoke() {
                return this.this$0.getEncryptionStatusSignal();
            }
        }), new Pair(CodecListSignal.INSTANCE.getInfo(), new Function0<CodecListSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$21
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CodecListSignal invoke() {
                return this.this$0.getCodecListSignal();
            }
        }), new Pair(SecurityProvidersSignal.INSTANCE.getInfo(), new Function0<SecurityProvidersSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$22
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SecurityProvidersSignal invoke() {
                return this.this$0.getSecurityProvidersSignal();
            }
        }), new Pair(ApplicationsListSignal.INSTANCE.getInfo(), new Function0<ApplicationsListSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$23
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ApplicationsListSignal invoke() {
                return this.this$0.getApplicationsListSignal();
            }
        }), new Pair(SystemApplicationsListSignal.INSTANCE.getInfo(), new Function0<SystemApplicationsListSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$24
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SystemApplicationsListSignal invoke() {
                return this.this$0.getSystemApplicationsListSignal();
            }
        }), new Pair(AdbEnabledSignal.INSTANCE.getInfo(), new Function0<AdbEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$25
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AdbEnabledSignal invoke() {
                return this.this$0.getAdbEnabledSignal();
            }
        }), new Pair(DevelopmentSettingsEnabledSignal.INSTANCE.getInfo(), new Function0<DevelopmentSettingsEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$26
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DevelopmentSettingsEnabledSignal invoke() {
                return this.this$0.getDevelopmentSettingsEnabledSignal();
            }
        }), new Pair(HttpProxySignal.INSTANCE.getInfo(), new Function0<HttpProxySignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$27
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final HttpProxySignal invoke() {
                return this.this$0.getHttpProxySignal();
            }
        }), new Pair(TransitionAnimationScaleSignal.INSTANCE.getInfo(), new Function0<TransitionAnimationScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$28
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TransitionAnimationScaleSignal invoke() {
                return this.this$0.getTransitionAnimationScaleSignal();
            }
        }), new Pair(WindowAnimationScaleSignal.INSTANCE.getInfo(), new Function0<WindowAnimationScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$29
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WindowAnimationScaleSignal invoke() {
                return this.this$0.getWindowAnimationScaleSignal();
            }
        }), new Pair(DataRoamingEnabledSignal.INSTANCE.getInfo(), new Function0<DataRoamingEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$30
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DataRoamingEnabledSignal invoke() {
                return this.this$0.getDataRoamingEnabledSignal();
            }
        }), new Pair(AccessibilityEnabledSignal.INSTANCE.getInfo(), new Function0<AccessibilityEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$31
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AccessibilityEnabledSignal invoke() {
                return this.this$0.getAccessibilityEnabledSignal();
            }
        }), new Pair(DefaultInputMethodSignal.INSTANCE.getInfo(), new Function0<DefaultInputMethodSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$32
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DefaultInputMethodSignal invoke() {
                return this.this$0.getDefaultInputMethodSignal();
            }
        }), new Pair(RttCallingModeSignal.INSTANCE.getInfo(), new Function0<RttCallingModeSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$33
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final RttCallingModeSignal invoke() {
                return this.this$0.getRttCallingModeSignal();
            }
        }), new Pair(TouchExplorationEnabledSignal.INSTANCE.getInfo(), new Function0<TouchExplorationEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$34
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TouchExplorationEnabledSignal invoke() {
                return this.this$0.getTouchExplorationEnabledSignal();
            }
        }), new Pair(AlarmAlertPathSignal.INSTANCE.getInfo(), new Function0<AlarmAlertPathSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$35
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AlarmAlertPathSignal invoke() {
                return this.this$0.getAlarmAlertPathSignal();
            }
        }), new Pair(DateFormatSignal.INSTANCE.getInfo(), new Function0<DateFormatSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$36
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DateFormatSignal invoke() {
                return this.this$0.getDateFormatSignal();
            }
        }), new Pair(EndButtonBehaviourSignal.INSTANCE.getInfo(), new Function0<EndButtonBehaviourSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$37
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final EndButtonBehaviourSignal invoke() {
                return this.this$0.getEndButtonBehaviourSignal();
            }
        }), new Pair(FontScaleSignal.INSTANCE.getInfo(), new Function0<FontScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$38
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final FontScaleSignal invoke() {
                return this.this$0.getFontScaleSignal();
            }
        }), new Pair(ScreenOffTimeoutSignal.INSTANCE.getInfo(), new Function0<ScreenOffTimeoutSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$39
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ScreenOffTimeoutSignal invoke() {
                return this.this$0.getScreenOffTimeoutSignal();
            }
        }), new Pair(TextAutoReplaceEnabledSignal.INSTANCE.getInfo(), new Function0<TextAutoReplaceEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$40
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TextAutoReplaceEnabledSignal invoke() {
                return this.this$0.getTextAutoReplaceEnabledSignal();
            }
        }), new Pair(TextAutoPunctuateSignal.INSTANCE.getInfo(), new Function0<TextAutoPunctuateSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$41
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TextAutoPunctuateSignal invoke() {
                return this.this$0.getTextAutoPunctuateSignal();
            }
        }), new Pair(Time12Or24Signal.INSTANCE.getInfo(), new Function0<Time12Or24Signal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$42
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Time12Or24Signal invoke() {
                return this.this$0.getTime12Or24Signal();
            }
        }), new Pair(IsPinSecurityEnabledSignal.INSTANCE.getInfo(), new Function0<IsPinSecurityEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$43
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final IsPinSecurityEnabledSignal invoke() {
                return this.this$0.isPinSecurityEnabledSignal();
            }
        }), new Pair(FingerprintSensorStatusSignal.INSTANCE.getInfo(), new Function0<FingerprintSensorStatusSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$44
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final FingerprintSensorStatusSignal invoke() {
                return this.this$0.getFingerprintSensorStatusSignal();
            }
        }), new Pair(RingtoneSourceSignal.INSTANCE.getInfo(), new Function0<RingtoneSourceSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$45
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final RingtoneSourceSignal invoke() {
                return this.this$0.getRingtoneSourceSignal();
            }
        }), new Pair(AvailableLocalesSignal.INSTANCE.getInfo(), new Function0<AvailableLocalesSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$46
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AvailableLocalesSignal invoke() {
                return this.this$0.getAvailableLocalesSignal();
            }
        }), new Pair(RegionCountrySignal.INSTANCE.getInfo(), new Function0<RegionCountrySignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$47
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final RegionCountrySignal invoke() {
                return this.this$0.getRegionCountrySignal();
            }
        }), new Pair(DefaultLanguageSignal.INSTANCE.getInfo(), new Function0<DefaultLanguageSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$48
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DefaultLanguageSignal invoke() {
                return this.this$0.getDefaultLanguageSignal();
            }
        }), new Pair(TimezoneSignal.INSTANCE.getInfo(), new Function0<TimezoneSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$49
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TimezoneSignal invoke() {
                return this.this$0.getTimezoneSignal();
            }
        }));
        Fingerprinter$Version fingerprinter$Version = Fingerprinter$Version.V_1;
        Fingerprinter$Version.Companion.getClass();
        if (version.compareTo(Fingerprinter$Version.V_4) <= 0 && version.compareTo(fingerprinter$Version) >= 0) {
            return CollectionsKt.s0(new Comparator() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int i2;
                    FingerprintingSignal fingerprintingSignal2 = (FingerprintingSignal) t;
                    Iterator it = listJ.iterator();
                    int i3 = 0;
                    int i4 = 0;
                    while (true) {
                        i2 = -1;
                        if (!it.hasNext()) {
                            i4 = -1;
                            break;
                        }
                        if (((Pair) it.next()).f87263a == fingerprintingSignal2.getInfo()) {
                            break;
                        }
                        i4++;
                    }
                    Integer numValueOf = Integer.valueOf(i4);
                    FingerprintingSignal fingerprintingSignal3 = (FingerprintingSignal) t2;
                    Iterator it2 = listJ.iterator();
                    while (it2.hasNext()) {
                        if (((Pair) it2.next()).f87263a == fingerprintingSignal3.getInfo()) {
                            i2 = i3;
                            break;
                        }
                        i3++;
                    }
                    return numValueOf.compareTo(Integer.valueOf(i2));
                }
            }, b0.r(a0.j(c.b(this, version, stabilityLevel), c.d(this, version, stabilityLevel), c.a(this, version, stabilityLevel), c.c(this, version, stabilityLevel))));
        }
        ArrayList arrayList = new ArrayList();
        for (Pair pair : listJ) {
            FingerprintingSignal.Info info = (FingerprintingSignal.Info) pair.f87263a;
            Function0 function0 = (Function0) pair.b;
            info.getClass();
            function0.getClass();
            if (info.getStabilityLevel().atLeastAsStableAs$fingerprint_release(stabilityLevel)) {
                Fingerprinter$Version addedInVersion = info.getAddedInVersion();
                Fingerprinter$Version removedInVersion = info.getRemovedInVersion();
                addedInVersion.getClass();
                if (version.getIntValue() < addedInVersion.getIntValue() || (removedInVersion != null && version.getIntValue() >= removedInVersion.getIntValue())) {
                    fingerprintingSignal = null;
                } else {
                    fingerprintingSignal = (FingerprintingSignal) function0.invoke();
                }
            } else {
                fingerprintingSignal = null;
            }
            if (fingerprintingSignal != null) {
                arrayList.add(fingerprintingSignal);
            }
        }
        return arrayList;
    }

    @NotNull
    public final SystemApplicationsListSignal getSystemApplicationsListSignal() {
        return (SystemApplicationsListSignal) this.systemApplicationsListSignal.getF87262a();
    }

    @NotNull
    public final TextAutoPunctuateSignal getTextAutoPunctuateSignal() {
        return (TextAutoPunctuateSignal) this.textAutoPunctuateSignal.getF87262a();
    }

    @NotNull
    public final TextAutoReplaceEnabledSignal getTextAutoReplaceEnabledSignal() {
        return (TextAutoReplaceEnabledSignal) this.textAutoReplaceEnabledSignal.getF87262a();
    }

    @NotNull
    public final Time12Or24Signal getTime12Or24Signal() {
        return (Time12Or24Signal) this.time12Or24Signal.getF87262a();
    }

    @NotNull
    public final TimezoneSignal getTimezoneSignal() {
        return (TimezoneSignal) this.timezoneSignal.getF87262a();
    }

    @NotNull
    public final TotalExternalStorageSpaceSignal getTotalExternalStorageSpaceSignal() {
        return (TotalExternalStorageSpaceSignal) this.totalExternalStorageSpaceSignal.getF87262a();
    }

    @NotNull
    public final TotalInternalStorageSpaceSignal getTotalInternalStorageSpaceSignal() {
        return (TotalInternalStorageSpaceSignal) this.totalInternalStorageSpaceSignal.getF87262a();
    }

    @NotNull
    public final TotalRamSignal getTotalRamSignal() {
        return (TotalRamSignal) this.totalRamSignal.getF87262a();
    }

    @NotNull
    public final TouchExplorationEnabledSignal getTouchExplorationEnabledSignal() {
        return (TouchExplorationEnabledSignal) this.touchExplorationEnabledSignal.getF87262a();
    }

    @NotNull
    public final TransitionAnimationScaleSignal getTransitionAnimationScaleSignal() {
        return (TransitionAnimationScaleSignal) this.transitionAnimationScaleSignal.getF87262a();
    }

    @NotNull
    public final WindowAnimationScaleSignal getWindowAnimationScaleSignal() {
        return (WindowAnimationScaleSignal) this.windowAnimationScaleSignal.getF87262a();
    }

    @NotNull
    public final IsPinSecurityEnabledSignal isPinSecurityEnabledSignal() {
        return (IsPinSecurityEnabledSignal) this.isPinSecurityEnabledSignal.getF87262a();
    }
}
