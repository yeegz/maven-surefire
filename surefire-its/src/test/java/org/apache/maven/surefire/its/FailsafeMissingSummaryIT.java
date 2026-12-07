/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */
package org.apache.maven.surefire.its;

import org.apache.maven.surefire.its.fixture.SurefireJUnit4IntegrationTestCase;
import org.junit.jupiter.api.Test;

/**
 * The summary file of a failing {@code integration-test} goal is deleted before {@code verify} runs. Verify must
 * fail the build instead of reading the missing file as "no tests to run" (#3614).
 */
public class FailsafeMissingSummaryIT extends SurefireJUnit4IntegrationTestCase {

    @Test
    public void verifyFailsWhenTheSummaryIsMissing() {
        unpack("/failsafe-missing-summary")
                .maven()
                .withFailure()
                .executeVerify()
                .verifyTextInLog("Tests run: 1, Failures: 1, Errors: 0, Skipped: 0")
                .verifyTextInLog("was written by the integration-test goal in this build but is missing now.");
    }
}
