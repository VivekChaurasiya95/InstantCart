package app.rive.runtime.kotlin.fonts;

import androidx.compose.foundation.text.v0;
import com.facebook.appevents.c;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import io.ktor.client.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.collections.w;
import kotlin.d;
import kotlin.io.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.h;
import kotlin.sequences.j;
import kotlin.sequences.s;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lapp/rive/runtime/kotlin/fonts/FontHelper;", "", "()V", "Companion", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FontHelper {
    public static final int $stable = 0;

    @NotNull
    private static final String TAG = "FontHelper";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final AtomicReference<Map<String, Fonts.Family>> familiesMapCache = new AtomicReference<>(null);

    @NotNull
    private static final AtomicReference<List<Fonts.Family>> familiesListCache = new AtomicReference<>(null);

    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J8\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0002J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J(\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\n2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\nH\u0002J+\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001aJ1\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\n2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001aJ\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u0010J\u0010\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010 \u001a\u00020\u0010J\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0014\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\nH\u0007J\u0013\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0000¢\u0006\u0002\b&J\u0019\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\nH\u0000¢\u0006\u0002\b(J:\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0+2\b\u0010,\u001a\u0004\u0018\u00010\u00042\b\u0010-\u001a\u0004\u0018\u00010\u00122\b\u0010.\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010/\u001a\u00020\fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\n0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lapp/rive/runtime/kotlin/fonts/FontHelper$Companion;", "", "()V", "TAG", "", "familiesListCache", "Ljava/util/concurrent/atomic/AtomicReference;", "", "Lapp/rive/runtime/kotlin/fonts/Fonts$Family;", "familiesMapCache", "", "filterFamilies", "", "families", "resultSet", "", "Lapp/rive/runtime/kotlin/fonts/Fonts$Font;", "weight", "Lapp/rive/runtime/kotlin/fonts/Fonts$Weight;", ComposeSessionReplayConstants.CSS.STYLE, "filterNonExistingFonts", "fontFamilies", "findMatches", "fontFamiliesList", "opts", "Lapp/rive/runtime/kotlin/fonts/Fonts$FontOpts;", "findMatches$kotlin_release", "getFallbackFont", "getFallbackFontBytes", "", "getFallbackFonts", "getFontBytes", "font", "getFontFile", "Ljava/io/File;", "getSystemFontList", "getSystemFonts", "loadFontList", "loadFontList$kotlin_release", "loadFonts", "loadFonts$kotlin_release", "processMatchingFamilies", "matchingFamiliesSequence", "Lkotlin/sequences/Sequence;", "requestedLang", "requestedWeight", "requestedStyle", "resetForTesting", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void filterFamilies(List<Fonts.Family> families, Set<Fonts.Font> resultSet, Fonts.Weight weight, String style) {
            Sequence<Fonts.Font> wVar;
            for (Fonts.Family family : families) {
                if (weight == null) {
                    wVar = new j(CollectionsKt.L(family.getFonts().values()), new v0(11), new b(8));
                } else {
                    List<Fonts.Font> list = family.getFonts().get(weight);
                    wVar = list != null ? new w(list, 1) : h.f87518a;
                }
                for (Fonts.Font font : wVar) {
                    if (style == null || StringsKt.T(style) || Intrinsics.e(font.getStyle(), style)) {
                        resultSet.add(font);
                    }
                }
            }
        }

        private final List<Fonts.Family> filterNonExistingFonts(List<Fonts.Family> fontFamilies) {
            if (fontFamilies.isEmpty()) {
                return fontFamilies;
            }
            ArrayList arrayList = new ArrayList();
            for (Fonts.Family family : fontFamilies) {
                Map<Fonts.Weight, List<Fonts.Font>> fonts = family.getFonts();
                LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(fonts.size()));
                Iterator<T> it = fonts.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    List list = (List) entry.getValue();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        if (FontHelper.INSTANCE.getFontFile((Fonts.Font) obj) != null) {
                            arrayList2.add(obj);
                        }
                    }
                    linkedHashMap.put(key, arrayList2);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    if (!((List) entry2.getValue()).isEmpty()) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                Fonts.Family family2 = !linkedHashMap2.isEmpty() ? new Fonts.Family(family.getName(), family.getVariant(), family.getLang(), linkedHashMap2) : null;
                if (family2 != null) {
                    arrayList.add(family2);
                }
            }
            return arrayList;
        }

        public static /* synthetic */ List findMatches$kotlin_release$default(Companion companion, Map map, Fonts.FontOpts fontOpts, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                fontOpts = Fonts.FontOpts.INSTANCE.getDEFAULT();
            }
            return companion.findMatches$kotlin_release((Map<String, Fonts.Family>) map, fontOpts);
        }

        public static /* synthetic */ Fonts.Font getFallbackFont$default(Companion companion, Fonts.FontOpts fontOpts, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                fontOpts = null;
            }
            return companion.getFallbackFont(fontOpts);
        }

        public static /* synthetic */ byte[] getFallbackFontBytes$default(Companion companion, Fonts.FontOpts fontOpts, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                fontOpts = null;
            }
            return companion.getFallbackFontBytes(fontOpts);
        }

        public static /* synthetic */ List getFallbackFonts$default(Companion companion, Fonts.FontOpts fontOpts, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                fontOpts = Fonts.FontOpts.INSTANCE.getDEFAULT();
            }
            return companion.getFallbackFonts(fontOpts);
        }

        private final List<Fonts.Font> processMatchingFamilies(Sequence<Fonts.Family> matchingFamiliesSequence, final String requestedLang, Fonts.Weight requestedWeight, String requestedStyle) {
            List listO = s.o(matchingFamiliesSequence);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listO) {
                String name = ((Fonts.Family) obj).getName();
                if (name == null || StringsKt.T(name)) {
                    arrayList2.add(obj);
                } else {
                    arrayList.add(obj);
                }
            }
            List<Fonts.Family> listS0 = CollectionsKt.s0(new Comparator() { // from class: app.rive.runtime.kotlin.fonts.FontHelper$Companion$processMatchingFamilies$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return Boolean.valueOf(Intrinsics.e(((Fonts.Family) t2).getLang(), requestedLang)).compareTo(Boolean.valueOf(Intrinsics.e(((Fonts.Family) t).getLang(), requestedLang)));
                }
            }, arrayList);
            List<Fonts.Family> listS1 = CollectionsKt.s0(new Comparator() { // from class: app.rive.runtime.kotlin.fonts.FontHelper$Companion$processMatchingFamilies$$inlined$sortedByDescending$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return Boolean.valueOf(Intrinsics.e(((Fonts.Family) t2).getLang(), requestedLang)).compareTo(Boolean.valueOf(Intrinsics.e(((Fonts.Family) t).getLang(), requestedLang)));
                }
            }, arrayList2);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            filterFamilies(listS0, linkedHashSet, requestedWeight, requestedStyle);
            filterFamilies(listS1, linkedHashSet, requestedWeight, requestedStyle);
            return CollectionsKt.E0(linkedHashSet);
        }

        @NotNull
        public final List<Fonts.Font> findMatches$kotlin_release(@NotNull Map<String, Fonts.Family> fontFamilies, @NotNull Fonts.FontOpts opts) {
            fontFamilies.getClass();
            opts.getClass();
            final String familyName = opts.getFamilyName();
            final String lang = opts.getLang();
            return processMatchingFamilies(s.l(s.f(r0.t(fontFamilies), new Function1<Map.Entry<? extends String, ? extends Fonts.Family>, Boolean>() { // from class: app.rive.runtime.kotlin.fonts.FontHelper$Companion$findMatches$matchingFamiliesSequence$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull Map.Entry<String, Fonts.Family> entry) {
                    entry.getClass();
                    Fonts.Family value = entry.getValue();
                    boolean z = true;
                    if ((familyName != null && !x.q(value.getName(), familyName, true)) || (lang != null && !Intrinsics.e(value.getLang(), lang))) {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            }), new Function1<Map.Entry<? extends String, ? extends Fonts.Family>, Fonts.Family>() { // from class: app.rive.runtime.kotlin.fonts.FontHelper$Companion$findMatches$matchingFamiliesSequence$2
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Fonts.Family invoke(@NotNull Map.Entry<String, Fonts.Family> entry) {
                    entry.getClass();
                    return entry.getValue();
                }
            }), opts.getLang(), opts.getWeight(), opts.getStyle());
        }

        /* JADX WARN: Failed to analyze thrown exceptions
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1013)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:967)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
         */
        public final Fonts.Font getFallbackFont(Fonts.FontOpts opts) {
            if (opts == null) {
                opts = Fonts.FontOpts.INSTANCE.getDEFAULT();
            }
            return (Fonts.Font) CollectionsKt.firstOrNull(getFallbackFonts(opts));
        }

        public final byte[] getFallbackFontBytes(Fonts.FontOpts opts) {
            if (opts == null) {
                opts = Fonts.FontOpts.INSTANCE.getDEFAULT();
            }
            Fonts.Font fallbackFont = getFallbackFont(opts);
            if (fallbackFont != null) {
                return FontHelper.INSTANCE.getFontBytes(fallbackFont);
            }
            return null;
        }

        @NotNull
        public final List<Fonts.Font> getFallbackFonts(@NotNull Fonts.FontOpts opts) {
            opts.getClass();
            List<Fonts.Family> systemFontList = getSystemFontList();
            if (!systemFontList.isEmpty()) {
                return findMatches$kotlin_release(systemFontList, opts);
            }
            LogInstrumentation.e(FontHelper.TAG, "getFallbackFonts: no system font found");
            return EmptyList.f87280a;
        }

        public final byte[] getFontBytes(@NotNull Fonts.Font font) throws IOException {
            font.getClass();
            File fontFile = getFontFile(font);
            if (fontFile == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fontFile);
            try {
                long length = fontFile.length();
                if (length > 2147483647L) {
                    throw new OutOfMemoryError("File " + fontFile + " is too big (" + length + " bytes) to fit in memory.");
                }
                int i2 = (int) length;
                byte[] bArrCopyOf = new byte[i2];
                int i3 = i2;
                int i4 = 0;
                while (i3 > 0) {
                    int i5 = fileInputStream.read(bArrCopyOf, i4, i3);
                    if (i5 < 0) {
                        break;
                    }
                    i3 -= i5;
                    i4 += i5;
                }
                if (i3 > 0) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, i4);
                } else {
                    int i6 = fileInputStream.read();
                    if (i6 != -1) {
                        a aVar = new a(8193);
                        aVar.write(i6);
                        in.swiggy.android.widget.list.unserviceable.restaurant.di.b.k(fileInputStream, aVar);
                        int size = aVar.size() + i2;
                        if (size < 0) {
                            throw new OutOfMemoryError("File " + fontFile + " is too big to fit in memory.");
                        }
                        byte[] bArrA = aVar.a();
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, size);
                        u.f(bArrA, i2, 0, aVar.size(), bArrCopyOf);
                    }
                }
                fileInputStream.close();
                return bArrCopyOf;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    c.j(fileInputStream, th);
                    throw th2;
                }
            }
        }

        public final File getFontFile(@NotNull final Fonts.Font font) {
            Object objInvoke;
            font.getClass();
            kotlin.sequences.u uVarL = s.l(CollectionsKt.L(SystemFontsParser.INSTANCE.getSYSTEM_FONTS_PATHS$kotlin_release()), new Function1<String, File>() { // from class: app.rive.runtime.kotlin.fonts.FontHelper$Companion$getFontFile$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final File invoke(@NotNull String str) {
                    str.getClass();
                    return new File(str, StringsKt.u0(font.getName()).toString());
                }
            });
            Iterator it = uVarL.f87531a.iterator();
            while (it.hasNext()) {
                objInvoke = uVarL.b.invoke(it.next());
                if (((File) objInvoke).exists()) {
                    return (File) objInvoke;
                }
            }
            objInvoke = null;
            return (File) objInvoke;
        }

        @NotNull
        public final List<Fonts.Family> getSystemFontList() {
            List<Fonts.Family> listLoadFontList$kotlin_release;
            List<Fonts.Family> list = (List) FontHelper.familiesListCache.get();
            if (list != null) {
                return list;
            }
            synchronized (this) {
                listLoadFontList$kotlin_release = (List) FontHelper.familiesListCache.get();
                if (listLoadFontList$kotlin_release == null) {
                    listLoadFontList$kotlin_release = FontHelper.INSTANCE.loadFontList$kotlin_release();
                }
            }
            return listLoadFontList$kotlin_release;
        }

        @d
        @NotNull
        public final Map<String, Fonts.Family> getSystemFonts() {
            Map<String, Fonts.Family> mapLoadFonts$kotlin_release;
            Map<String, Fonts.Family> map = (Map) FontHelper.familiesMapCache.get();
            if (map != null) {
                return map;
            }
            synchronized (this) {
                mapLoadFonts$kotlin_release = (Map) FontHelper.familiesMapCache.get();
                if (mapLoadFonts$kotlin_release == null) {
                    mapLoadFonts$kotlin_release = FontHelper.INSTANCE.loadFonts$kotlin_release();
                }
            }
            return mapLoadFonts$kotlin_release;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0070  */
        @NotNull
        public final List<Fonts.Family> loadFontList$kotlin_release() throws IOException {
            Object objInvoke;
            List<Fonts.Family> fontsXML$kotlin_release;
            kotlin.sequences.u uVarL = s.l(kotlin.collections.x.r(new String[]{SystemFontsParser.FONTS_XML_PATH, SystemFontsParser.SYSTEM_FONTS_XML_PATH, SystemFontsParser.FALLBACK_FONTS_XML_PATH}), new Function1<String, File>() { // from class: app.rive.runtime.kotlin.fonts.FontHelper$Companion$loadFontList$validPath$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final File invoke(@NotNull String str) {
                    str.getClass();
                    return new File(str);
                }
            });
            Iterator it = uVarL.f87531a.iterator();
            do {
                if (!it.hasNext()) {
                    objInvoke = null;
                    break;
                }
                objInvoke = uVarL.b.invoke(it.next());
            } while (!((File) objInvoke).exists());
            File file = (File) objInvoke;
            if (file != null) {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    try {
                        fontsXML$kotlin_release = SystemFontsParser.INSTANCE.parseFontsXML$kotlin_release(fileInputStream);
                    } catch (Exception e2) {
                        LogInstrumentation.e(FontHelper.TAG, "Error parsing fonts XML: " + e2.getMessage(), e2);
                        fontsXML$kotlin_release = EmptyList.f87280a;
                    }
                    fileInputStream.close();
                    if (fontsXML$kotlin_release == null) {
                        LogInstrumentation.w(FontHelper.TAG, "No valid system font XML file found at expected paths.");
                        fontsXML$kotlin_release = EmptyList.f87280a;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        c.j(fileInputStream, th);
                        throw th2;
                    }
                }
            } else {
                LogInstrumentation.w(FontHelper.TAG, "No valid system font XML file found at expected paths.");
                fontsXML$kotlin_release = EmptyList.f87280a;
            }
            List<Fonts.Family> listFilterNonExistingFonts = filterNonExistingFonts(fontsXML$kotlin_release);
            FontHelper.familiesListCache.set(listFilterNonExistingFonts);
            return listFilterNonExistingFonts;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0072  */
        @NotNull
        public final Map<String, Fonts.Family> loadFonts$kotlin_release() throws IOException {
            Object objInvoke;
            Map<String, Fonts.Family> mapC;
            kotlin.sequences.u uVarL = s.l(kotlin.collections.x.r(new String[]{SystemFontsParser.FONTS_XML_PATH, SystemFontsParser.SYSTEM_FONTS_XML_PATH, SystemFontsParser.FALLBACK_FONTS_XML_PATH}), new Function1<String, File>() { // from class: app.rive.runtime.kotlin.fonts.FontHelper$Companion$loadFonts$validPath$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final File invoke(@NotNull String str) {
                    str.getClass();
                    return new File(str);
                }
            });
            Iterator it = uVarL.f87531a.iterator();
            do {
                if (!it.hasNext()) {
                    objInvoke = null;
                    break;
                }
                objInvoke = uVarL.b.invoke(it.next());
            } while (!((File) objInvoke).exists());
            File file = (File) objInvoke;
            if (file != null) {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    try {
                        mapC = SystemFontsParser.INSTANCE.parseFontsXMLMap$kotlin_release(fileInputStream);
                    } catch (Exception e2) {
                        LogInstrumentation.e(FontHelper.TAG, "Error parsing fonts XML: " + e2.getMessage(), e2);
                        mapC = p0.c();
                    }
                    fileInputStream.close();
                    if (mapC == null) {
                        LogInstrumentation.w(FontHelper.TAG, "No valid system font XML file found at expected paths.");
                        mapC = p0.c();
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        c.j(fileInputStream, th);
                        throw th2;
                    }
                }
            } else {
                LogInstrumentation.w(FontHelper.TAG, "No valid system font XML file found at expected paths.");
                mapC = p0.c();
            }
            Map<String, Fonts.Family> mapFilterNonExistingFonts = filterNonExistingFonts(mapC);
            FontHelper.familiesMapCache.set(mapFilterNonExistingFonts);
            return mapFilterNonExistingFonts;
        }

        public final void resetForTesting() {
            FontHelper.familiesMapCache.set(null);
            FontHelper.familiesListCache.set(null);
        }

        private Companion() {
        }

        public static /* synthetic */ List findMatches$kotlin_release$default(Companion companion, List list, Fonts.FontOpts fontOpts, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                fontOpts = Fonts.FontOpts.INSTANCE.getDEFAULT();
            }
            return companion.findMatches$kotlin_release((List<Fonts.Family>) list, fontOpts);
        }

        @NotNull
        public final List<Fonts.Font> findMatches$kotlin_release(@NotNull List<Fonts.Family> fontFamiliesList, @NotNull Fonts.FontOpts opts) {
            fontFamiliesList.getClass();
            opts.getClass();
            final String familyName = opts.getFamilyName();
            final String lang = opts.getLang();
            return processMatchingFamilies(s.f(new w(fontFamiliesList, 1), new Function1<Fonts.Family, Boolean>() { // from class: app.rive.runtime.kotlin.fonts.FontHelper$Companion$findMatches$matchingFamiliesSequence$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull Fonts.Family family) {
                    family.getClass();
                    boolean z = true;
                    if ((familyName != null && !x.q(family.getName(), familyName, true)) || (lang != null && !Intrinsics.e(family.getLang(), lang))) {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            }), opts.getLang(), opts.getWeight(), opts.getStyle());
        }

        private final Map<String, Fonts.Family> filterNonExistingFonts(Map<String, Fonts.Family> fontFamilies) {
            String name;
            if (fontFamilies.isEmpty()) {
                return fontFamilies;
            }
            List<Fonts.Family> listFilterNonExistingFonts = filterNonExistingFonts(CollectionsKt.E0(fontFamilies.values()));
            int iA = o0.a(b0.q(listFilterNonExistingFonts, 10));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (Object obj : listFilterNonExistingFonts) {
                Fonts.Family family = (Fonts.Family) obj;
                String name2 = family.getName();
                if (name2 != null && name2.length() != 0) {
                    name = family.getName();
                } else {
                    name = ((Fonts.Font) CollectionsKt.U(b0.r(family.getFonts().values()))).getName();
                }
                linkedHashMap.put(name, obj);
            }
            return linkedHashMap;
        }
    }
}
