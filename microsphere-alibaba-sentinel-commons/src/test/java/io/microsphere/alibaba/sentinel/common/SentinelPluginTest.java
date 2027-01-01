/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package io.microsphere.alibaba.sentinel.common;

import com.alibaba.csp.sentinel.EntryType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.alibaba.csp.sentinel.EntryType.OUT;
import static io.microsphere.alibaba.sentinel.common.constants.SentinelConstants.DEFAULT_ORIGIN;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link SentinelPlugin} Test
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @see SentinelPlugin
 * @since 1.0.0
 */
class SentinelPluginTest {

    private SentinelPlugin plugin;

    @BeforeEach
    void setUp() {
        this.plugin = new SentinelPlugin() {
            @Override
            public boolean isAutoInstalled() {
                return false;
            }

            @Override
            public void setEnabled(boolean enabled) {

            }

            @Override
            public String getName() {
                return "test";
            }

            @Override
            public String getOrigin() {
                return "";
            }

            @Override
            public int getResourceType() {
                return 0;
            }

            @Override
            public EntryType getTrafficType() {
                return OUT;
            }
        };
    }

    @Test
    void testGetters() {
        assertEquals("test", plugin.getName());
        assertEquals("microsphere_sentinel_test_context", plugin.getContextName());
        assertEquals(DEFAULT_ORIGIN, plugin.getOrigin());
        assertTrue(plugin.isEnabled());
    }
}
