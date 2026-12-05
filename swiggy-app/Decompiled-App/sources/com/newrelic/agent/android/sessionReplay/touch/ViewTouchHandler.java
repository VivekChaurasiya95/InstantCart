package com.newrelic.agent.android.sessionReplay.touch;

import android.view.View;
import android.view.ViewGroup;
import com.newrelic.agent.android.sessionReplay.SessionReplayConfiguration;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.sessionReplay.internal.NewRelicIdGenerator;
import com.newrelic.agent.android.sessionReplay.internal.ViewPrivacyUtils;
import com.newrelic.agent.android.util.ComposeChecker;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class ViewTouchHandler {
    private final SessionReplayConfiguration sessionReplayConfiguration;

    public ViewTouchHandler(SessionReplayConfiguration sessionReplayConfiguration) {
        this.sessionReplayConfiguration = sessionReplayConfiguration;
    }

    private boolean checkMaskUnMaskViewClass(Set<String> set, View view) {
        for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (set.contains(superclass.getName())) {
                return true;
            }
        }
        return false;
    }

    private boolean isViewContainsPoint(View view, int i2, int i3) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i4 = iArr[0];
        int i5 = iArr[1];
        return i2 >= i4 && i2 <= view.getWidth() + i4 && i3 >= i5 && i3 <= view.getHeight() + i5;
    }

    public Object findViewAtCoords(View view, int i2, int i3) {
        if (view == null || !isViewContainsPoint(view, i2, i3)) {
            return null;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                Object objFindViewAtCoords = findViewAtCoords(viewGroup.getChildAt(childCount), i2, i3);
                if (objFindViewAtCoords != null) {
                    if (ComposeChecker.isComposeUsed(view.getContext()) && (objFindViewAtCoords instanceof View)) {
                        ((View) objFindViewAtCoords).getParent();
                    }
                    return objFindViewAtCoords;
                }
            }
        }
        return view;
    }

    public View getMaskedViewIfNeeded(View view, boolean z) {
        if (view == null || ViewPrivacyUtils.hasBlockedAncestor(view)) {
            return null;
        }
        String effectivePrivacyTag = ViewPrivacyUtils.getEffectivePrivacyTag(view);
        boolean z2 = true;
        boolean z3 = ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(effectivePrivacyTag) || (view.getTag() != null && this.sessionReplayConfiguration.shouldUnmaskViewTag(view.getTag().toString())) || checkMaskUnMaskViewClass(this.sessionReplayConfiguration.getUnmaskedViewClasses(), view);
        if (!ComposeSessionReplayConstants.PrivacyTags.MASK.equals(effectivePrivacyTag) && ((view.getTag() == null || !this.sessionReplayConfiguration.shouldMaskViewTag(view.getTag().toString())) && !checkMaskUnMaskViewClass(this.sessionReplayConfiguration.getMaskedViewClasses(), view))) {
            z2 = false;
        }
        if ((!z || z3) && (z || !z2)) {
            return view;
        }
        return null;
    }

    public int getViewStableId(View view) {
        if (view == null) {
            return -1;
        }
        Integer numValueOf = (Integer) view.getTag(-876067254);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(NewRelicIdGenerator.generateId());
            view.setTag(-876067254, numValueOf);
        }
        return numValueOf.intValue();
    }
}
