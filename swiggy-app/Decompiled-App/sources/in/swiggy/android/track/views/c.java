package in.swiggy.android.track.views;

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.work.impl.model.p;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.JsonSyntaxException;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.compact.item.compose.factory.j;
import in.swiggy.android.widget.instamart.item.grid.viewModel.l;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;
import in.swiggy.dls.giftstore_component_kit.product_item.model.SpacingElement;
import in.swiggy.dls.giftstore_component_kit.product_item.model.TextElement;
import in.swiggy.dls.giftstore_component_kit.product_item.model.ThemeConfig;
import in.swiggy.dls.giftstore_component_kit.product_item.model.ViewTypeConfig;
import io.github.jamsesso.jsonlogic.ast.JsonLogicParseException;
import io.github.jamsesso.jsonlogic.evaluator.expressions.g;
import io.github.jamsesso.jsonlogic.evaluator.expressions.h;
import io.github.jamsesso.jsonlogic.evaluator.expressions.i;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.dls.imageloading.f, in.swiggy.android.dls.imageloading.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f67897a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f67898c;

    public c(int i2) {
        switch (i2) {
            case 5:
                this.f67897a = new int[16];
                this.b = new int[16];
                this.f67898c = new int[16];
                break;
            default:
                this.f67897a = new ConcurrentHashMap();
                this.b = new ConcurrentHashMap();
                a(g.f85763d);
                a(g.f85764e);
                a(g.f85765f);
                a(g.f85766g);
                a(g.f85767h);
                a(g.f85768i);
                a(g.f85769j);
                a(i.b);
                a(i.f85777c);
                a(i.f85778d);
                a(i.f85779e);
                a(io.github.jamsesso.jsonlogic.evaluator.expressions.d.b);
                a(io.github.jamsesso.jsonlogic.evaluator.expressions.d.f85759c);
                a(io.github.jamsesso.jsonlogic.evaluator.expressions.c.f85753c);
                a(io.github.jamsesso.jsonlogic.evaluator.expressions.a.f85743d);
                a(io.github.jamsesso.jsonlogic.evaluator.expressions.c.f85756f);
                a(io.github.jamsesso.jsonlogic.evaluator.expressions.a.f85746g);
                a(h.f85774e);
                a(h.f85775f);
                a(io.github.jamsesso.jsonlogic.evaluator.expressions.b.f85750e);
                a(io.github.jamsesso.jsonlogic.evaluator.expressions.b.f85751f);
                a(io.github.jamsesso.jsonlogic.evaluator.expressions.e.b);
                a(io.github.jamsesso.jsonlogic.evaluator.expressions.a.f85744e);
                a(io.github.jamsesso.jsonlogic.evaluator.expressions.a.f85742c);
                a(io.github.jamsesso.jsonlogic.evaluator.expressions.a.f85745f);
                a(io.github.jamsesso.jsonlogic.evaluator.expressions.a.b);
                a(io.github.jamsesso.jsonlogic.evaluator.expressions.b.f85748c);
                a(io.github.jamsesso.jsonlogic.evaluator.expressions.b.f85749d);
                a(io.github.jamsesso.jsonlogic.evaluator.expressions.c.f85755e);
                a(io.github.jamsesso.jsonlogic.evaluator.expressions.c.f85754d);
                a(io.github.jamsesso.jsonlogic.evaluator.expressions.c.b);
                a(io.github.jamsesso.jsonlogic.evaluator.expressions.c.f85757g);
                a(h.f85772c);
                a(h.f85773d);
                break;
        }
    }

    public static boolean f(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (!(obj instanceof Number)) {
            if (obj instanceof String) {
                return !((String) obj).isEmpty();
            }
            if (obj instanceof Collection) {
                return !((Collection) obj).isEmpty();
            }
            return !obj.getClass().isArray() || Array.getLength(obj) > 0;
        }
        if (obj instanceof Double) {
            Double d2 = (Double) obj;
            if (d2.isNaN()) {
                return false;
            }
            if (d2.isInfinite()) {
                return true;
            }
        }
        if (obj instanceof Float) {
            Float f2 = (Float) obj;
            if (f2.isNaN()) {
                return false;
            }
            if (f2.isInfinite()) {
                return true;
            }
        }
        return ((Number) obj).doubleValue() != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        ImageView imageView = (ImageView) this.f67897a;
        CriticalCommsWidgetView criticalCommsWidgetView = (CriticalCommsWidgetView) this.b;
        if (imageView != criticalCommsWidgetView.f67864a.G) {
            return;
        }
        imageView.post(new com.moengage.pushbase.activities.d(27, imageView, criticalCommsWidgetView, (in.swiggy.android.dls.imageloading.e) this.f67898c));
    }

    public void a(io.github.jamsesso.jsonlogic.evaluator.c cVar) {
        ((ConcurrentHashMap) this.b).put(cVar.b(), cVar);
        this.f67898c = null;
    }

    public Object b(String str, HashMap map) throws JsonLogicParseException {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f67897a;
        if (!concurrentHashMap.containsKey(str)) {
            try {
                concurrentHashMap.put(str, io.github.jamsesso.jsonlogic.ast.g.a("$", io.github.jamsesso.jsonlogic.ast.g.f85737a.parse(str)));
            } catch (JsonSyntaxException e2) {
                throw new JsonLogicParseException(e2);
            }
        }
        if (((io.github.jamsesso.jsonlogic.evaluator.b) this.f67898c) == null) {
            this.f67898c = new io.github.jamsesso.jsonlogic.evaluator.b((ConcurrentHashMap) this.b);
        }
        return ((io.github.jamsesso.jsonlogic.evaluator.b) this.f67898c).a((io.github.jamsesso.jsonlogic.ast.c) concurrentHashMap.get(str), map, "$");
    }

    public int c(SpacingElement spacingElement) {
        int i2;
        int i3;
        spacingElement.getClass();
        j jVar = (j) this.f67898c;
        Resources resources = (Resources) jVar.f69688c;
        spacingElement.getClass();
        int i4 = in.swiggy.dls.giftstore_component_kit.product_item.styleProvider.a.f83389a[((ViewTypeConfig) jVar.b).ordinal()];
        if (i4 == 1) {
            int i5 = in.swiggy.dls.giftstore_component_kit.product_item.styleProvider.a.b[spacingElement.ordinal()];
            if (i5 == 1) {
                i2 = in.swiggy.dls.giftstore_component_kit.product_item.model.f.f83380a;
            } else if (i5 == 2) {
                i2 = in.swiggy.dls.giftstore_component_kit.product_item.model.f.b;
            } else if (i5 == 3) {
                i2 = in.swiggy.dls.giftstore_component_kit.product_item.model.f.f83381c;
            } else if (i5 == 4) {
                i2 = in.swiggy.dls.giftstore_component_kit.product_item.model.f.f83382d;
            } else {
                if (i5 != 5) {
                    p.j();
                    return 0;
                }
                i2 = in.swiggy.dls.giftstore_component_kit.product_item.model.f.f83383e;
            }
            return resources.getDimensionPixelSize(i2);
        }
        if (i4 != 2) {
            p.j();
            return 0;
        }
        int i6 = in.swiggy.dls.giftstore_component_kit.product_item.styleProvider.a.b[spacingElement.ordinal()];
        if (i6 == 1) {
            i3 = in.swiggy.dls.giftstore_component_kit.product_item.model.f.f83384f;
        } else if (i6 == 2) {
            i3 = in.swiggy.dls.giftstore_component_kit.product_item.model.f.f83385g;
        } else if (i6 == 3) {
            i3 = in.swiggy.dls.giftstore_component_kit.product_item.model.f.f83386h;
        } else if (i6 == 4) {
            i3 = in.swiggy.dls.giftstore_component_kit.product_item.model.f.f83387i;
        } else {
            if (i6 != 5) {
                p.j();
                return 0;
            }
            i3 = in.swiggy.dls.giftstore_component_kit.product_item.model.f.f83388j;
        }
        return resources.getDimensionPixelSize(i3);
    }

    public TextColor d(TextElement textElement) {
        textElement.getClass();
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = (in.swiggy.android.widget.compact.item.v2.compose.factory.j) this.b;
        ThemeConfig themeConfig = (ThemeConfig) jVar.b;
        int i2 = in.swiggy.dls.giftstore_component_kit.product_item.styleProvider.b.f83390a[((ViewTypeConfig) jVar.f69783c).ordinal()];
        if (i2 == 1) {
            if (themeConfig == ThemeConfig.DARK) {
                return in.swiggy.android.widget.compact.item.v2.compose.factory.j.u(textElement);
            }
            switch (in.swiggy.dls.giftstore_component_kit.product_item.styleProvider.b.b[textElement.ordinal()]) {
                case 1:
                    return TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                case 2:
                    return TextColor.TEXT_COLOR_LOW_EMPHASIS;
                case 3:
                    return TextColor.TEXT_COLOR_LOW_EMPHASIS;
                case 4:
                    return TextColor.COLOR_POSITIVE;
                case 5:
                    return TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                case 6:
                    return TextColor.TEXT_COLOR_LOW_EMPHASIS;
                default:
                    p.j();
                    return null;
            }
        }
        if (i2 != 2) {
            p.j();
            return null;
        }
        if (themeConfig == ThemeConfig.DARK) {
            return in.swiggy.android.widget.compact.item.v2.compose.factory.j.u(textElement);
        }
        switch (in.swiggy.dls.giftstore_component_kit.product_item.styleProvider.b.b[textElement.ordinal()]) {
            case 1:
                return TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            case 2:
                return TextColor.TEXT_COLOR_LOW_EMPHASIS;
            case 3:
                return TextColor.TEXT_COLOR_LOW_EMPHASIS;
            case 4:
                return TextColor.COLOR_POSITIVE;
            case 5:
                return TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            case 6:
                return TextColor.TEXT_COLOR_LOW_EMPHASIS;
            default:
                p.j();
                return null;
        }
    }

    public TextStyleV2 e(TextElement textElement) {
        textElement.getClass();
        in.swiggy.android.imshoppinglist.databinding.f fVar = (in.swiggy.android.imshoppinglist.databinding.f) this.f67897a;
        fVar.getClass();
        textElement.getClass();
        int i2 = in.swiggy.dls.giftstore_component_kit.product_item.styleProvider.c.f83391a[((ViewTypeConfig) fVar.b).ordinal()];
        if (i2 == 1) {
            switch (in.swiggy.dls.giftstore_component_kit.product_item.styleProvider.c.b[textElement.ordinal()]) {
                case 1:
                    return TextStyleV2.BODY2_NEUTRAL_BOLD;
                case 2:
                    return TextStyleV2.BODY2_NEUTRAL_REGULAR;
                case 3:
                    return TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                case 4:
                    return TextStyleV2.BODY3_NEUTRAL_BOLD;
                case 5:
                    return TextStyleV2.BODY1_NEUTRAL_BOLD;
                case 6:
                    return TextStyleV2.BODY2_NEUTRAL_REGULAR;
                default:
                    p.j();
                    return null;
            }
        }
        if (i2 != 2) {
            p.j();
            return null;
        }
        switch (in.swiggy.dls.giftstore_component_kit.product_item.styleProvider.c.b[textElement.ordinal()]) {
            case 1:
                return TextStyleV2.BODY2_NEUTRAL_BOLD;
            case 2:
                return TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            case 3:
                return TextStyleV2.CAPTION_NEUTRAL_BOLD;
            case 4:
                return TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            case 5:
                return TextStyleV2.BODY2_NEUTRAL_BOLD;
            case 6:
                return TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            default:
                p.j();
                return null;
        }
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void s(Drawable drawable) throws JSONException {
        CroutonView croutonView = (CroutonView) this.f67897a;
        in.swiggy.dls.componentkit.basecrouton.models.h hVar = (in.swiggy.dls.componentkit.basecrouton.models.h) this.b;
        int i2 = CroutonView.f80181i;
        if (croutonView.o(hVar)) {
            ((ShapeableImageView) this.f67898c).setImageDrawable(drawable);
            in.swiggy.dls.componentkit.databinding.h hVar2 = croutonView.f80185e;
            if (croutonView.o(hVar)) {
                in.swiggy.android.foodcartcommons.services.c.a0(hVar2.f80498c, hVar.f80031g);
                in.swiggy.android.foodcartcommons.services.c.Z(hVar2.f80498c, true);
            }
            hVar.f80032h.invoke();
        }
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void u() {
        CroutonView croutonView = (CroutonView) this.f67897a;
        in.swiggy.dls.componentkit.basecrouton.models.h hVar = (in.swiggy.dls.componentkit.basecrouton.models.h) this.b;
        int i2 = CroutonView.f80181i;
        if (croutonView.o(hVar)) {
            croutonView.n();
        }
    }

    public c(ThemeConfig themeConfig, ViewTypeConfig viewTypeConfig, Resources resources) {
        themeConfig.getClass();
        viewTypeConfig.getClass();
        resources.getClass();
        this.f67897a = new in.swiggy.android.imshoppinglist.databinding.f(viewTypeConfig);
        this.b = new in.swiggy.android.widget.compact.item.v2.compose.factory.j(themeConfig, viewTypeConfig);
        this.f67898c = new j(viewTypeConfig, resources);
    }

    public /* synthetic */ c(View view, Object obj, Object obj2) {
        this.f67897a = view;
        this.b = obj;
        this.f67898c = obj2;
    }

    public c(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags) {
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        this.f67897a = sharedPreferences;
        this.b = iFeatureFlags;
        this.f67898c = new l(sharedPreferences, iFeatureFlags);
    }
}
