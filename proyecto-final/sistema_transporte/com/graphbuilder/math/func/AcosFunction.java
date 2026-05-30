/*
 * Decompiled with CFR 0.152.
 */
package com.graphbuilder.math.func;

import com.graphbuilder.math.func.Function;

public class AcosFunction
implements Function {
    @Override
    public double of(double[] d, int numParam) {
        return Math.acos(d[0]);
    }

    @Override
    public boolean acceptNumParam(int numParam) {
        return numParam == 1;
    }

    public String toString() {
        return "acos(x)";
    }
}

